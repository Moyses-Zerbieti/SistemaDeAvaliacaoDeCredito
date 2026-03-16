package io.github.moyses_zerbieti.msavaliadorcredito.model;

public class ProtocoloSoliticacaoCartao {

    private String procolo;

    public ProtocoloSoliticacaoCartao(String procolo) {
        this.procolo = procolo;
    }

    public ProtocoloSoliticacaoCartao() {
    }

    public String getProcolo() {
        return procolo;
    }

    public void setProcolo(String procolo) {
        this.procolo = procolo;
    }
}
