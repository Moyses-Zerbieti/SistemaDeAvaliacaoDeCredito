package io.github.moyses_zerbieti.msavaliadorcredito.model;

import java.math.BigDecimal;

public class CartaoAprovado {
    private String cartao;
    private String bandeira;
    private BigDecimal limiteAprovado;

    public CartaoAprovado(String cartao, String bandeira, BigDecimal limiteAprovado) {
        this.cartao = cartao;
        this.bandeira = bandeira;
        this.limiteAprovado = limiteAprovado;
    }

    public CartaoAprovado(){

    }

    public String getCartao() {
        return cartao;
    }

    public void setCartao(String cartao) {
        this.cartao = cartao;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }

    public BigDecimal getLimiteAprovado() {
        return limiteAprovado;
    }

    public void setLimiteAprovado(BigDecimal limiteAprovado) {
        this.limiteAprovado = limiteAprovado;
    }
}
