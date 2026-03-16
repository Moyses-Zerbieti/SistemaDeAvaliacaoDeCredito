package io.github.moyses_zerbieti.msavaliadorcredito.model;


import java.util.List;

public class SituacaoCliente {


    private DadosCliente cliente;
    private List<CartaoCLiente> cartoes;

    public SituacaoCliente(DadosCliente cliente, List<CartaoCLiente> cartoes) {
        this.cliente = cliente;
        this.cartoes = cartoes;
    }

    public SituacaoCliente() {
    }

    public DadosCliente getCliente() {
        return cliente;
    }

    public void setCliente(DadosCliente cliente) {
        this.cliente = cliente;
    }

    public List<CartaoCLiente> getCartoes() {
        return cartoes;
    }

    public void setCartoes(List<CartaoCLiente> cartoes) {
        this.cartoes = cartoes;
    }

}
