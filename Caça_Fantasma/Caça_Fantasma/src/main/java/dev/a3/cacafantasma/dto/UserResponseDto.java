package dev.a3.cacafantasma.dto;

import java.time.LocalDateTime;

public class UserResponseDto {

    private Long id;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;
    private LocalDateTime dataCriacao;
    private String mensagem;

    public UserResponseDto(Long id, String nome, String email, String cpf, String telefone, LocalDateTime dataCriacao, String mensagem) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.cpf = cpf;
        this.telefone = telefone;
        this.dataCriacao = dataCriacao;
        this.mensagem = mensagem;
    }

    public UserResponseDto(String mensagem) {
        this.mensagem = mensagem;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getCpf() { return cpf; }
    public String getTelefone() { return telefone; }
    public LocalDateTime getDataCriacao() { return dataCriacao; }
    public String getMensagem() { return mensagem; }
}
