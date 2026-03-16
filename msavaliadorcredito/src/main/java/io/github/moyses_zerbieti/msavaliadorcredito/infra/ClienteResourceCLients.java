package io.github.moyses_zerbieti.msavaliadorcredito.infra;

import io.github.moyses_zerbieti.msavaliadorcredito.model.DadosCliente;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(value = "msclientes", path = "/clientes")
public interface ClienteResourceCLients {

    @GetMapping("/{cpf}")
     ResponseEntity<DadosCliente> dadosCliente(@PathVariable String cpf);

}