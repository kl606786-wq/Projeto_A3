package dev.a3.cacafantasma.dto;

import java.time.LocalDateTime;

public class BancosSegurosResponseDto {

    private Long id;
    private String nomeBancoSeguro;
    private Integer cnpjBancoSeguro;
    private Integer contratoBancoSeguro;
    private String linksBancoSeguro;
    private String appBancoSeguro;
    private LocalDateTime dataCriacao;

    public BancosSegurosResponseDto() {
    }

    public BancosSegurosResponseDto(Long id, String nomeBancoSeguro, Integer cnpjBancoSeguro,
                                    Integer contratoBancoSeguro, String linksBancoSeguro,
                                    String appBancoSeguro, LocalDateTime dataCriacao) {
        this.id = id;
        this.nomeBancoSeguro = nomeBancoSeguro;
        this.cnpjBancoSeguro = cnpjBancoSeguro;
        this.contratoBancoSeguro = contratoBancoSeguro;
        this.linksBancoSeguro = linksBancoSeguro;
        this.appBancoSeguro = appBancoSeguro;
        this.dataCriacao = dataCriacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeBancoSeguro() {
        return nomeBancoSeguro;
    }

    public void setNomeBancoSeguro(String nomeBancoSeguro) {
        this.nomeBancoSeguro = nomeBancoSeguro;
    }

    public Integer getCnpjBancoSeguro() {
        return cnpjBancoSeguro;
    }

    public void setCnpjBancoSeguro(Integer cnpjBancoSeguro) {
        this.cnpjBancoSeguro = cnpjBancoSeguro;
    }

    public Integer getContratoBancoSeguro() {
        return contratoBancoSeguro;
    }

    public void setContratoBancoSeguro(Integer contratoBancoSeguro) {
        this.contratoBancoSeguro = contratoBancoSeguro;
    }

    public String getLinksBancoSeguro() {
        return linksBancoSeguro;
    }

    public void setLinksBancoSeguro(String linksBancoSeguro) {
        this.linksBancoSeguro = linksBancoSeguro;
    }

    public String getAppBancoSeguro() {
        return appBancoSeguro;
    }

    public void setAppBancoSeguro(String appBancoSeguro) {
        this.appBancoSeguro = appBancoSeguro;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }
}
