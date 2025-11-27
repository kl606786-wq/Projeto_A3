package dev.a3.cacafantasma.dto;

public class BancosSegurosConsultaDto {

    private String nomeBanco;
    private boolean seguro;
    private String mensagem;

    public BancosSegurosConsultaDto(String nomeBanco, boolean seguro, String mensagem) {
        this.nomeBanco = nomeBanco;
        this.seguro = seguro;
        this.mensagem = mensagem;
    }

    public String getNomeBanco() {
        return nomeBanco;
    }

    public boolean isSeguro() {
        return seguro;
    }

    public String getMensagem() {
        return mensagem;
    }
}
