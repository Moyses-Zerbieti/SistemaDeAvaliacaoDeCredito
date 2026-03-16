package io.github.moyses_zerbieti.msavaliadorcredito.model;

import java.math.BigDecimal;

public class CartaoCLiente {
    private String nomeCartao;
    private String bandeira;
    private BigDecimal limiteLiberado;

    public CartaoCLiente(String nomeCartao, String bandeira, BigDecimal limiteLiberado) {
        this.nomeCartao = nomeCartao;
        this.bandeira = bandeira;
        this.limiteLiberado = limiteLiberado;
    }

    public CartaoCLiente() {
    }

    public String getNomeCartao() {
        return nomeCartao;
    }

    public void setNomeCartao(String nomeCartao) {
        this.nomeCartao = nomeCartao;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    public BigDecimal getLimiteLiberado() {
        return limiteLiberado;
    }

    public void setLimiteLiberado(BigDecimal limiteLiberado) {
        this.limiteLiberado = limiteLiberado;
    }
}
