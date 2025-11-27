"use strict";

// ---------- Controle de Autenticação ----------
function checkAuthentication() {
  const currentUser = localStorage.getItem("auth_current_user");
  if (!currentUser) {
    // Redirecionar para login se não estiver autenticado
    window.location.href = "auth.html";
    return false;
  }
  return true;
}

function loadUserInfo() {
  const currentUser = localStorage.getItem("auth_current_user");
  if (currentUser) {
    const user = JSON.parse(currentUser);
    const userGreeting = document.getElementById("user-greeting");
    if (userGreeting) {
      userGreeting.textContent = `Olá, ${user.name}!`;
    }
  }
}

function logout() {
  if (confirm("Tem certeza que deseja sair?")) {
    localStorage.removeItem("auth_current_user");
    localStorage.removeItem("auth_remember");
    window.location.href = "auth.html";
  }
}

// Armazenamento local dos links
let links = JSON.parse(localStorage.getItem("links") || "[]");

// Elementos do DOM
const linkForm = document.getElementById("link-form");
const suspectUrlInput = document.getElementById("suspect-url");
const linksTableBody = document.getElementById("links-table-body");
const checkResult = document.getElementById("check-result");

document.addEventListener("DOMContentLoaded", () => {
  // Verificar autenticação
  if (!checkAuthentication()) {
    return;
  }

  // Carregar informações do usuário
  loadUserInfo();

  // Configurar botão de logout
  const logoutBtn = document.getElementById("logout-btn");
  if (logoutBtn) {
    logoutBtn.addEventListener("click", logout);
  }

  // ---------------- Navigation links ----------------
  const navLinks = Array.from(document.querySelectorAll("nav a"));
  navLinks.forEach((link) => {
    link.addEventListener("click", (e) => {
      e.preventDefault();
      console.log("Navegação clicada:", link.textContent.trim());
      navLinks.forEach((a) => a.classList.remove("active"));
      link.classList.add("active");
    });
  });

  // ---------------- Heuristic URL processor ----------------
  window.processSuspectLink = (url) => {
    console.log("Processando link suspeito:", url);
    if (!url || typeof url !== "string") {
      return { valid: false, reason: "URL inválida" };
    }

    try {
      const parsed = new URL(url);
      const hostname = parsed.hostname.toLowerCase();
      const suspiciousPatterns = [
        /bit\.ly$/,
        /tinyurl\./,
        /^\d+\.\d+\.\d+\.\d+$/,
      ];
      const suspicious = suspiciousPatterns.some(
        (r) => r.test(hostname) || r.test(url)
      );
      if (suspicious) {
        return {
          valid: false,
          reason: "URL usa domínio encurtador ou formato suspeito",
        };
      }

      if ((parsed.search || "").length > 100) {
        return { valid: false, reason: "URL contém parâmetros muito longos" };
      }

      return {
        valid: true,
        reason: "Nenhuma heurística simples encontrou problemas",
      };
    } catch (err) {
      return { valid: false, reason: "Não foi possível analisar a URL" };
    }
  };

  // ---------------- CRUD Functions ----------------
  function saveToLocalStorage() {
    localStorage.setItem("links", JSON.stringify(links));
  }

  function createLink(url) {
    const link = {
      id: Date.now().toString(),
      url: url,
      status: "Pendente",
      createdAt: new Date().toISOString(),
    };
    links.push(link);
    saveToLocalStorage();
    displayLinks();
    return link;
  }

  function displayLinks() {
    linksTableBody.innerHTML = "";
    links.forEach((link) => {
      const row = document.createElement("tr");
      row.innerHTML = `
                <td>${link.url}</td>
                <td>${link.status}</td>
                <td>
                    <button onclick="editLink('${link.id}')" class="btn-edit">✏️</button>
                    <button onclick="deleteLink('${link.id}')" class="btn-delete">🗑️</button>
                    <button onclick="checkLink('${link.id}')" class="btn-check">🔍</button>
                </td>
            `;
      linksTableBody.appendChild(row);
    });
  }

  window.editLink = function (id) {
    const link = links.find((l) => l.id === id);
    if (link) {
      suspectUrlInput.value = link.url;
      links = links.filter((l) => l.id !== id);
      saveToLocalStorage();
      displayLinks();
    }
  };

  window.deleteLink = function (id) {
    if (confirm("Tem certeza que deseja excluir este link?")) {
      links = links.filter((link) => link.id !== id);
      saveToLocalStorage();
      displayLinks();
    }
  };

  // ====== 🔑 AQUI ENTRA A VALIDAÇÃO NO BACK-END ======
  window.checkLink = async function (id) {
    const link = links.find((l) => l.id === id);
    if (!link) {
      return;
    }

    const url = (link.url || "").trim();
    if (!url) {
      return;
    }

    // Mostra estado de verificação
    if (checkResult) {
      checkResult.style.display = "block";
      checkResult.classList.remove("success", "warn", "info");
      checkResult.classList.add("info");
      checkResult.textContent = "Verificando no banco de dados...";
    }

    try {
      const response = await fetch(
        `http://localhost:8081/bancos/verificar?valor=${encodeURIComponent(
          url
        )}`
      );

      if (response.ok) {
        // Está cadastrado na tabela de bancos seguros
        link.status = "Seguro";
        saveToLocalStorage();
        displayLinks();

        if (checkResult) {
          checkResult.classList.remove("warn", "info");
          checkResult.classList.add("success");
          checkResult.textContent =
            "Link seguro! Está na lista de bancos confiáveis.";
        }
      } else if (response.status === 404) {
        // Não está na lista de bancos — aplica heurística local
        const result = processSuspectLink(url);
        link.status = result.valid ? "Suspeito" : "Suspeito";
        saveToLocalStorage();
        displayLinks();

        if (checkResult) {
          checkResult.classList.remove("success", "info");
          checkResult.classList.add(result.valid ? "info" : "warn");
          checkResult.textContent = result.valid
            ? "Não está na lista de bancos confiáveis, mas nenhuma característica muito suspeita foi encontrada."
            : "Não está na lista de bancos confiáveis e apresenta características suspeitas.";
        }
      } else {
        // Outro tipo de erro do backend
        if (checkResult) {
          checkResult.classList.remove("success");
          checkResult.classList.add("warn");
          checkResult.textContent = "Erro ao consultar o banco de dados.";
        }
      }
    } catch (err) {
      console.error("Erro ao chamar backend /bancos/verificar", err);
      if (checkResult) {
        checkResult.classList.remove("success");
        checkResult.classList.add("warn");
        checkResult.textContent = "Erro ao conectar com o servidor.";
      }
    }
  };

  // ---------------- Event Listeners ----------------
  linkForm.addEventListener("submit", (e) => {
    e.preventDefault();
    const url = suspectUrlInput.value.trim();

    if (url) {
      createLink(url);
      suspectUrlInput.value = "";
    }
  });

  document.getElementById("check-btn").addEventListener("click", () => {
    const url = suspectUrlInput.value.trim();
    if (url) {
      const link = createLink(url);
      checkLink(link.id);
    }
  });

  // Inicializar a exibição
  displayLinks();

  // ---------------- Audit: footer links ----------------
  const footerLinks = Array.from(document.querySelectorAll(".footer-right a"));
  footerLinks.forEach((link) => {
    link.addEventListener("click", () => {
      const info = {
        event: "footer-link-click",
        href: link.href,
        text: link.textContent.trim(),
        timestamp: new Date().toISOString(),
      };
      console.log("Audit event:", info);
    });
  });
});
