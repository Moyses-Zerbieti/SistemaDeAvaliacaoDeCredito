package io.github.moyses_zerbieti.msclientes.dto;

import io.github.moyses_zerbieti.msclientes.model.Cliente;

public class ClienteRequest {

    private String nome;

    private String cpf;

    private Integer idade;

    public String getNome() {
        return nome;
    }

    public Cliente toEntity(){
        return new Cliente(nome, cpf, idade);
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }
}
