package io.github.moyses_zerbeiti.mscartoes.dto;

import io.github.moyses_zerbeiti.mscartoes.model.BandeiraCartao;
import io.github.moyses_zerbeiti.mscartoes.model.Cartao;

import java.math.BigDecimal;

public class CartaoDto {

    private String nomeCartao;

    private BandeiraCartao bandeira;

    private BigDecimal renda;

    private BigDecimal limiteBasico;

    public Cartao toModel(){
        return  new Cartao(nomeCartao, bandeira, renda, limiteBasico);

    }

    public String getNomeCartao() {
        return nomeCartao;
    }

    public void setNomeCartao(String nomeCartao) {
        this.nomeCartao = nomeCartao;
    }

    public BandeiraCartao getBandeira() {
        return bandeira;
    }

    public void setBandeira(BandeiraCartao bandeira) {
        this.bandeira = bandeira;
    }

    public BigDecimal getRenda() {
        return renda;
    }

    public void setRenda(BigDecimal renda) {
        this.renda = renda;
    }

    public BigDecimal getLimiteBasico() {
        return limiteBasico;
    }

    public void setLimiteBasico(BigDecimal limiteBasico) {
        this.limiteBasico = limiteBasico;
    }
}
