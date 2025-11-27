package dev.a3.cacafantasma.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BancosSegurosRequestDto {

    @NotBlank(message = "Nome do banco é obrigatório")
    private String nomeBancoSeguro;

    @NotNull(message = "CNPJ é obrigatório")
    private Integer cnpjBancoSeguro;

    @NotNull(message = "Contrato é obrigatório")
    private Integer contratoBancoSeguro;

    private String linksBancoSeguro;
    private String appBancoSeguro;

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
}
