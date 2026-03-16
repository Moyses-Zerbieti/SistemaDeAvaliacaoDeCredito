package io.github.moyses_zerbieti.msclientes.controller;

import io.github.moyses_zerbieti.msclientes.dto.ClienteRequest;
import io.github.moyses_zerbieti.msclientes.model.Cliente;
import io.github.moyses_zerbieti.msclientes.service.ClienteService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("clientes")
public class ClienteController {

    private final Logger log = LoggerFactory.
            getLogger(ClienteController.class);

    private final ClienteService service;

    public ClienteController(ClienteService service) {
        this.service = service;
    }

    @GetMapping()
    public String status(){
        log.info("Obtendo detalhes do microsservice de CLientes");
        return "ok";
    }

    @PostMapping
    public ResponseEntity<?> salvarCLiente(@RequestBody ClienteRequest clientePraSalvar){
        Cliente clienteSalvo = clientePraSalvar.toEntity();
        service.salvarCLiente(clienteSalvo);
        URI header = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .query("cpf={cpf}")
                .buildAndExpand(clienteSalvo.getCpf())
                .toUri();
        return ResponseEntity.created(header).build();
    }

    @GetMapping("/{cpf}")
    public ResponseEntity<?> dadosCliente(@PathVariable String cpf){

        Optional<Cliente> cliente = service.obterCLientePorCpf(cpf);

        if (cliente.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(cliente.get());
    }
}