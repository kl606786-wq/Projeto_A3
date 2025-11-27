"use strict";

// Troca total do localStorage por API real
const API_USER = "http://localhost:8081/Usuario";

// Alternar formulários
window.toggleForms = function () {
  document.getElementById("login-form").classList.toggle("active");
  document.getElementById("signup-form").classList.toggle("active");
  clearErrors();
};

// Limpar mensagens
function clearErrors() {
  document.getElementById("login-error").textContent = "";
  document.getElementById("signup-error").textContent = "";
}

// Validar email simples
function validateEmail(email) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
}

// 🔐 LOGIN → via API
document
  .getElementById("login-submit")
  .addEventListener("submit", async (e) => {
    e.preventDefault();
    clearErrors();

    const email = document.getElementById("login-email").value.trim();
    const senha = document.getElementById("login-password").value;
    const errorDiv = document.getElementById("login-error");

    if (!validateEmail(email)) {
      errorDiv.textContent = "Por favor, insira um email válido.";
      return;
    }
    if (!senha) {
      errorDiv.textContent = "Por favor, insira sua senha.";
      return;
    }

    try {
      const response = await fetch(`${API_USER}/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, senha }),
      });

      const result = await response.json();

      if (result.mensagem !== "Login realizado com sucesso") {
        errorDiv.textContent = "Email ou senha incorretos.";
        return;
      }

      // Salvar sessão
      localStorage.setItem(
        "auth_current_user",
        JSON.stringify({
          id: result.id,
          name: result.nome,
          email: result.email,
        })
      );

      window.location.href = "index.html";
    } catch (error) {
      errorDiv.textContent = "Erro no servidor. Tente novamente.";
    }
  });

// 🆕 CADASTRO → Envia para API
document
  .getElementById("signup-submit")
  .addEventListener("submit", async (e) => {
    e.preventDefault();
    clearErrors();

    const nome = document.getElementById("signup-name").value.trim();
    const email = document.getElementById("signup-email").value.trim();
    const senha = document.getElementById("signup-password").value;
    const confirm = document.getElementById("signup-confirm").value;
    const terms = document.getElementById("signup-terms").checked;
    const errorDiv = document.getElementById("signup-error");

    if (!nome)
      return (errorDiv.textContent = "Por favor, insira seu nome completo.");
    if (!validateEmail(email))
      return (errorDiv.textContent = "Por favor, insira um email válido.");
    if (!senha || senha.length < 6)
      return (errorDiv.textContent =
        "A senha deve ter no mínimo 6 caracteres.");
    if (senha !== confirm)
      return (errorDiv.textContent = "As senhas não coincidem.");
    if (!terms)
      return (errorDiv.textContent = "Você deve aceitar os Termos de Serviço.");

    try {
      const response = await fetch(API_USER, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
          nome,
          email,
          senha,
          cpf: "000",
          telefone: "000",
        }),
      });

      const result = await response.json();

      if (!result.data) {
        errorDiv.textContent = result.mensagem || "Erro ao criar usuário.";
        return;
      }

      alert("Usuário cadastrado com sucesso!");
      toggleForms();
    } catch (err) {
      errorDiv.textContent = "Erro ao comunicar com o servidor.";
    }
  });

// Redirecionar se já estiver logado
document.addEventListener("DOMContentLoaded", () => {
  if (localStorage.getItem("auth_current_user")) {
    window.location.href = "index.html";
  }
});
