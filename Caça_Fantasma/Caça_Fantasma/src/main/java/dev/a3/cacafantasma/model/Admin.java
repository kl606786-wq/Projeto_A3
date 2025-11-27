package dev.a3.cacafantasma.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_admin")
@Getter
@Setter
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Admin")
    private Long idAdmin;

    @Column(name = "Nome", nullable = false)
    private String nome;

    @Column(name = "Email", nullable = false, unique = true)
    private String email;

    @Column(name = "Senha", nullable = false)
    private String senha;

    @CreationTimestamp
    @Column(name = "Data_Criacao", updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "CPF", nullable = false)
    private String cpf;

    @Column(name = "Telefone", nullable = false)
    private String telefone;
}
