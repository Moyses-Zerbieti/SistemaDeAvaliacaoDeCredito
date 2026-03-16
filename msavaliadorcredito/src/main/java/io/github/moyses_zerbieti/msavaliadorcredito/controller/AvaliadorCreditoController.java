package io.github.moyses_zerbieti.msavaliadorcredito.controller;

import io.github.moyses_zerbieti.msavaliadorcredito.exception.DadosCLienteNotFoundException;
import io.github.moyses_zerbieti.msavaliadorcredito.exception.ErroComunicacaoMicrosservicesException;
import io.github.moyses_zerbieti.msavaliadorcredito.exception.ErroSolicitacaoCartaoException;
import io.github.moyses_zerbieti.msavaliadorcredito.model.*;
import io.github.moyses_zerbieti.msavaliadorcredito.service.AvaliadorCreditoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("avaliacoes-credito")
public class AvaliadorCreditoController {
    private final Logger log =
            LoggerFactory.getLogger(AvaliadorCreditoController.class);

    private final AvaliadorCreditoService avaliadorCreditoService;

    public AvaliadorCreditoController(AvaliadorCreditoService avaliadorCreditoService){
        this.avaliadorCreditoService = avaliadorCreditoService;
    }

    @GetMapping
    public String status() {
        log.info("Verificando o load Balancer no microsservice de avaliação de Crédito");
        return "ok";
    }

    @GetMapping("situacao-cliente/{cpf}")
    public ResponseEntity consultaSituacaoCLiente(@PathVariable String cpf){
        try{
            SituacaoCliente situacaoCliente = avaliadorCreditoService.obterSituacaoCliente(cpf);
            return ResponseEntity.ok(situacaoCliente);

        }catch (DadosCLienteNotFoundException e){
            return ResponseEntity.notFound().build();
        }catch (ErroComunicacaoMicrosservicesException e) {
            return ResponseEntity.status(HttpStatus.resolve(e.getStatus())).body(e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity realizarAvaliacao(@RequestBody DadosAvaliacao dados){
        try{

           RetornoAvaliacaoCliente retornoAvaliacaoCliente = avaliadorCreditoService
                   .realizarAvaliacao(dados.getCpf(), dados.getRenda());
           return ResponseEntity.ok(retornoAvaliacaoCliente);

        }catch (DadosCLienteNotFoundException e){
            return ResponseEntity.notFound().build();
        }catch (ErroComunicacaoMicrosservicesException e) {
            return ResponseEntity.status(HttpStatus.resolve(e.getStatus())).body(e.getMessage());
        }
    }

    @PostMapping("solicitacoes-cartao")
    public ResponseEntity solicitarCartao(@RequestBody DadosSolicitacaoEmissaoCartao dados){
        try {
            var solicitacao = avaliadorCreditoService.solicitarEmissaoCartao(dados);
            return ResponseEntity.ok(solicitacao);

        }catch (ErroSolicitacaoCartaoException e){
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }
}