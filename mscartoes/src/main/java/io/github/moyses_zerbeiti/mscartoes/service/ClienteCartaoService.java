package io.github.moyses_zerbeiti.mscartoes.service;

import io.github.moyses_zerbeiti.mscartoes.model.ClienteCartao;
import io.github.moyses_zerbeiti.mscartoes.repository.ClienteCartaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteCartaoService {

    private final ClienteCartaoRepository repository;

    public ClienteCartaoService(ClienteCartaoRepository repository) {
        this.repository = repository;
    }

    public List<ClienteCartao> listarCartoesByCpf(String cpf){
        return repository.findByCpf(cpf);
    }
}
