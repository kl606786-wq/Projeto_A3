package dev.a3.cacafantasma.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "tb_bancos_seguros")
@Getter
@Setter
public class BancosSeguros {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Banco_Seguro")
    private Long idBancoSeguro;

    @Column(name = "Nome_Banco_Seguro", nullable = false)
    private String nomeBancoSeguro;

    @Column(name = "CNPJ_Banco_Seguro", nullable = false)
    private Integer cnpjBancoSeguro;

    @Column(name = "Contrato_Banco_Seguro", nullable = false)
    private int contratoBancoSeguro;

    @CreationTimestamp
    @Column(name = "Data_Criacao", updatable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "Links_Banco_Seguro")
    private String linksBancoSeguro;

    @Column(name = "App_Banco_Seguro")
    private String appBancoSeguro;
}
