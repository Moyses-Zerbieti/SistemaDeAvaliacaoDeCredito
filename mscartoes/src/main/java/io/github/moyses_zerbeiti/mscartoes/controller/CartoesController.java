package io.github.moyses_zerbeiti.mscartoes.controller;

import io.github.moyses_zerbeiti.mscartoes.dto.CartaoDto;
import io.github.moyses_zerbeiti.mscartoes.dto.CartoesPorCLienteDto;
import io.github.moyses_zerbeiti.mscartoes.model.Cartao;
import io.github.moyses_zerbeiti.mscartoes.model.ClienteCartao;
import io.github.moyses_zerbeiti.mscartoes.service.CartaoService;
import io.github.moyses_zerbeiti.mscartoes.service.ClienteCartaoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("cartoes")
public class CartoesController {

    private final Logger log = LoggerFactory.getLogger(CartoesController.class);

    private final CartaoService service;
    private final ClienteCartaoService serviceClienteCartao;

    public CartoesController(CartaoService service, ClienteCartaoService serviceClienteCartao) {
        this.service = service;
        this.serviceClienteCartao = serviceClienteCartao;
    }

    @GetMapping
    public String status(){
        log.info("Verificando LoadBalancer do Microsservice de Cartões");
        return "ok";
    }

    @PostMapping
    public ResponseEntity<?> cadastrar(@RequestBody CartaoDto cartaoDto){
        Cartao cartaoSalvo = cartaoDto.toModel();
        service.salvarCartao(cartaoSalvo);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/{renda}")
    public ResponseEntity<List<Cartao>> obterCartoesRendaAte(@PathVariable Long renda){
        List<Cartao> listaCartoes = service.obterCartoesRendaMenorIgual(renda);
        return ResponseEntity.ok().body(listaCartoes);
    }

    @GetMapping("cpf/{cpf}")
    public ResponseEntity <List<CartoesPorCLienteDto>> getCartoesByCliente(@PathVariable String cpf){
        List<ClienteCartao> lista = serviceClienteCartao.listarCartoesByCpf(cpf);
        List<CartoesPorCLienteDto> resultList = lista
                .stream()
                .map(CartoesPorCLienteDto::fromModel)
                .collect(Collectors.toList());
        return ResponseEntity.ok(resultList);
    }

}
