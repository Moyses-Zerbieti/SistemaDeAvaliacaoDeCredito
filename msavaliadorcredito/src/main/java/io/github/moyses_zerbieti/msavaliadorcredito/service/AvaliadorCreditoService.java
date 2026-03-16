package io.github.moyses_zerbieti.msavaliadorcredito.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.google.common.math.BigIntegerMath;
import feign.FeignException;
import io.github.moyses_zerbieti.msavaliadorcredito.exception.DadosCLienteNotFoundException;
import io.github.moyses_zerbieti.msavaliadorcredito.exception.ErroComunicacaoMicrosservicesException;
import io.github.moyses_zerbieti.msavaliadorcredito.exception.ErroSolicitacaoCartaoException;
import io.github.moyses_zerbieti.msavaliadorcredito.infra.CartoesResourceCLients;
import io.github.moyses_zerbieti.msavaliadorcredito.infra.ClienteResourceCLients;
import io.github.moyses_zerbieti.msavaliadorcredito.infra.mqueue.SolitacaoEmissaoCartaoPublisher;
import io.github.moyses_zerbieti.msavaliadorcredito.model.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class AvaliadorCreditoService {

    private final ClienteResourceCLients resourceCLients;
    private final CartoesResourceCLients cartoesResourceCLients;
    private final SolitacaoEmissaoCartaoPublisher emissaoCartaoPublisher;

    public AvaliadorCreditoService(
            ClienteResourceCLients resourceCLients,
            CartoesResourceCLients  cartoesResourceCLients,
            SolitacaoEmissaoCartaoPublisher emissaoCartaoPublisher) {
        this.resourceCLients = resourceCLients;
        this.cartoesResourceCLients = cartoesResourceCLients;
        this.emissaoCartaoPublisher = emissaoCartaoPublisher;
    }

    public SituacaoCliente obterSituacaoCliente(String cpf)
            throws DadosCLienteNotFoundException, ErroComunicacaoMicrosservicesException{

        try{

        ResponseEntity <DadosCliente>  dadosClienteResponse = resourceCLients.dadosCliente(cpf);
        ResponseEntity<List<CartaoCLiente>> cartoesResponse = cartoesResourceCLients.getCartoesByCliente(cpf);


        DadosCliente dadosCliente = dadosClienteResponse.getBody();
        List<CartaoCLiente> cartaoCLiente = cartoesResponse.getBody();

        return new SituacaoCliente(dadosCliente, cartaoCLiente);

    } catch (FeignException.FeignClientException e){

            if (HttpStatus.NOT_FOUND.value() == e.status()){
            throw new DadosCLienteNotFoundException();
            }
            throw new ErroComunicacaoMicrosservicesException(e.getMessage(), e.status());
        }
    }


    public RetornoAvaliacaoCliente realizarAvaliacao(String cpf, Long renda)
    throws DadosCLienteNotFoundException, ErroComunicacaoMicrosservicesException{
        try{
            ResponseEntity <DadosCliente> dadosClienteResponse = resourceCLients.dadosCliente(cpf);
            ResponseEntity <List<Cartao>> cartaoResponse = cartoesResourceCLients.obterCartoesRendaAte(renda);

            List<Cartao> cartoes = cartaoResponse.getBody();
            var listaCartoesAprovados = cartoes.stream().map(cartao -> {

                DadosCliente dadosCliente = dadosClienteResponse.getBody();
                BigDecimal limiteBasico = cartao.getLimiteBasico();
                BigDecimal idade = BigDecimal.valueOf(dadosCliente.getIdade());
                var fator = idade.divide(BigDecimal.valueOf(10));
                BigDecimal limiteAprovado = fator.multiply(limiteBasico);


                CartaoAprovado aprovado = new CartaoAprovado();
                aprovado.setCartao(cartao.getNomeCartao());
                aprovado.setBandeira(cartao.getBandeira());
                aprovado.setLimiteAprovado(limiteAprovado);

                return aprovado;

            }).collect(Collectors.toList());

            return new RetornoAvaliacaoCliente(listaCartoesAprovados);


        } catch (FeignException.FeignClientException e){

            if (HttpStatus.NOT_FOUND.value() == e.status()){
                throw new DadosCLienteNotFoundException();
            }
            throw new ErroComunicacaoMicrosservicesException(e.getMessage(), e.status());
        }
    }

    public Object solicitarEmissaoCartao(DadosSolicitacaoEmissaoCartao dados){
        try{
            emissaoCartaoPublisher.solicitarCartao(dados);
            var protocolo = UUID.randomUUID().toString();
            return new ProtocoloSoliticacaoCartao(protocolo);

        } catch (JsonProcessingException e) {
            throw new ErroSolicitacaoCartaoException(e.getMessage());
        }

    }
}

