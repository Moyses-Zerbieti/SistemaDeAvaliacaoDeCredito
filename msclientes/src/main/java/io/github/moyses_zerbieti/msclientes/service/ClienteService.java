package io.github.moyses_zerbieti.msclientes.service;

import io.github.moyses_zerbieti.msclientes.model.Cliente;
import io.github.moyses_zerbieti.msclientes.repository.ClienteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository repository;

    public ClienteService(ClienteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Cliente salvarCLiente(Cliente clienteSalvo){
        repository.save(clienteSalvo);
        return clienteSalvo;
    }

    @Transactional
    public Optional<Cliente> obterCLientePorCpf(String cpf){
        return repository.findByCpf(cpf);
    }
}
