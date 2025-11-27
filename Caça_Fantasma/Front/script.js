"use strict";

const API_URL = "http://localhost:8081/usuario";

// Alternar entre login e cadastro
window.toggleForms = function () {
  document.getElementById("login-form").classList.toggle("active");
  document.getElementById("signup-form").classList.toggle("active");
  clearErrors();
};

// Limpar mensagens de erro
function clearErrors() {
  document.getElementById("login-error").textContent = "";
  document.getElementById("signup-error").textContent = "";
}

// ---- Função para remover máscara ----
function onlyDigits(str) {
  return (str || "").replace(/\D/g, "");
}

// ---- CADASTRO ----
document
  .getElementById("signup-form")
  .addEventListener("submit", async function (e) {
    e.preventDefault();
    clearErrors();

    const name = document.getElementById("signup-name").value.trim();
    const email = document.getElementById("signup-email").value.trim();
    const phone = onlyDigits(
      document.getElementById("signup-phone").value.trim()
    );
    const cpf = onlyDigits(document.getElementById("signup-cpf").value.trim());
    const password = document.getElementById("signup-password").value.trim();
    const confirm = document.getElementById("signup-confirm").value.trim();

    if (password !== confirm) {
      document.getElementById("signup-error").textContent =
        "As senhas não conferem.";
      return;
    }

    const data = {
      nome: name,
      email: email,
      senha: password,
      telefone: phone,
      cpf: cpf,
    };

    try {
      const response = await fetch(`${API_URL}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data),
      });

      if (!response.ok) throw new Error("Erro no cadastro");

      alert("🎉 Usuário cadastrado com sucesso!");
      toggleForms();
    } catch (error) {
      document.getElementById("signup-error").textContent =
        "Erro ao cadastrar usuário.";
    }
  });

// ---- LOGIN ----
document
  .getElementById("login-form")
  .addEventListener("submit", async function (e) {
    e.preventDefault();
    clearErrors();

    const email = document.getElementById("login-email").value.trim();
    const password = document.getElementById("login-password").value.trim();

    const data = { email: email, senha: password };

    try {
      const response = await fetch(`${API_URL}/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(data),
      });

      if (!response.ok) throw new Error("Login falhou");

      alert("🔐 Login realizado com sucesso!");
      window.location.href = "index.html";
    } catch (error) {
      document.getElementById("login-error").textContent =
        "Email ou senha inválidos.";
    }
  });
