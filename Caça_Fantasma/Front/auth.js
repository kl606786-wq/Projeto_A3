"use strict";

const API_URL = "http://localhost:8081/usuario";

// =======================
// LOGIN
// =======================
document
  .getElementById("login-form")
  .addEventListener("submit", async function (e) {
    e.preventDefault();

    const email = document.getElementById("login-email").value.trim();
    const senha = document.getElementById("login-password").value.trim();

    if (!email || !senha) {
      document.getElementById("login-error").textContent =
        "Preencha todos os campos.";
      return;
    }

    try {
      const response = await fetch(`${API_URL}/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, senha }),
      });

      const result = await response.json();

      if (result.success) {
        // Salvar usuário logado
        localStorage.setItem("auth_current_user", JSON.stringify(result.data));

        alert("Login realizado com sucesso!");
        window.location.href = "index.html";
      } else {
        document.getElementById("login-error").textContent =
          "Usuário ou senha inválidos.";
      }
    } catch (error) {
      document.getElementById("login-error").textContent =
        "Erro ao conectar com o servidor!";
    }
  });

// =======================
// CADASTRO
// =======================
document
  .getElementById("signup-form")
  .addEventListener("submit", async function (e) {
    e.preventDefault();

    const nome = document.getElementById("signup-name").value.trim();
    const email = document.getElementById("signup-email").value.trim();
    const senha = document.getElementById("signup-password").value.trim();
    const confirm = document.getElementById("signup-confirm").value.trim();
    const cpf = document.getElementById("signup-cpf").value.trim();
    const telefone = document.getElementById("signup-phone").value.trim();

    // validações simples
    if (!nome || !email || !senha || !confirm || !cpf || !telefone) {
      document.getElementById("signup-error").textContent =
        "Preencha todos os campos!";
      return;
    }

    if (senha !== confirm) {
      document.getElementById("signup-error").textContent =
        "As senhas não conferem!";
      return;
    }

    try {
      const response = await fetch(`${API_URL}`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ nome, email, senha, cpf, telefone }),
      });

      const result = await response.json();

      if (result.success) {
        alert("Conta criada com sucesso! Faça login.");

        // troca para tela de login
        document.getElementById("login-form").classList.add("active");
        document.getElementById("signup-form").classList.remove("active");
      } else {
        document.getElementById("signup-error").textContent =
          result.message || "Erro ao cadastrar!";
      }
    } catch (error) {
      document.getElementById("signup-error").textContent =
        "Erro ao conectar com o servidor!";
    }
  });

// =======================
// Alternar entre tela de login/cadastro
// =======================
window.toggleForms = function () {
  document.getElementById("login-form").classList.toggle("active");
  document.getElementById("signup-form").classList.toggle("active");

  // limpa erros ao trocar telas
  document.getElementById("login-error").textContent = "";
  document.getElementById("signup-error").textContent = "";
};
