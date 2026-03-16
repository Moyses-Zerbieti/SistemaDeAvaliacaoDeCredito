package io.github.moyses_zerbeiti.mscartoes.dto;

import io.github.moyses_zerbeiti.mscartoes.model.ClienteCartao;

import java.math.BigDecimal;

public class CartoesPorCLienteDto {

    private String nomeCartao;
    private String bandeira;
    private BigDecimal limiteLiberado;

    public CartoesPorCLienteDto(String nomeCartao, String bandeira, BigDecimal limiteLiberado) {
        this.nomeCartao = nomeCartao;
        this.bandeira = bandeira;
        this.limiteLiberado = limiteLiberado;
    }

    public static CartoesPorCLienteDto fromModel(ClienteCartao model) {
        return new CartoesPorCLienteDto(
                model.getCartao().getNomeCartao(),
                model.getCartao().getBandeira().toString(),
                model.getLimite()
        );
    }



    public String getNomeCartao() {
        return nomeCartao;
    }

    public void setNomeCartao(String nomeCartao) {
        this.nomeCartao = nomeCartao;
    }

    public BigDecimal getLimiteLiberado() {
        return limiteLiberado;
    }

    public void setLimiteLiberado(BigDecimal limiteLiberado) {
        this.limiteLiberado = limiteLiberado;
    }

    public String getBandeira() {
        return bandeira;
    }

    public void setBandeira(String bandeira) {
        this.bandeira = bandeira;
    }
}
