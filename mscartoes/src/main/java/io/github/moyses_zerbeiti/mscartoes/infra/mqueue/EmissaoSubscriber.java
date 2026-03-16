package io.github.moyses_zerbeiti.mscartoes.infra.mqueue;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.github.moyses_zerbeiti.mscartoes.model.Cartao;
import io.github.moyses_zerbeiti.mscartoes.model.ClienteCartao;
import io.github.moyses_zerbeiti.mscartoes.model.DadosSolicitacaoEmissaoCartao;
import io.github.moyses_zerbeiti.mscartoes.repository.CartaoRepository;
import io.github.moyses_zerbeiti.mscartoes.repository.ClienteCartaoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;


@Component
public class EmissaoSubscriber {

    private final Logger log = LoggerFactory.getLogger(EmissaoSubscriber.class);
    private final CartaoRepository cartaoRepository;
    private final ClienteCartaoRepository clienteCartaoRepository;

    public EmissaoSubscriber(CartaoRepository cartaoRepository, ClienteCartaoRepository clienteCartaoRepository) {
        this.cartaoRepository = cartaoRepository;
        this.clienteCartaoRepository = clienteCartaoRepository;
    }

    @RabbitListener(queues = "${mq.queues.emissao-cartoes}")
    public void receberSolicitacaoEmissao(@Payload String payload) {
        try {
            var mapper = new ObjectMapper();
            DadosSolicitacaoEmissaoCartao dados = mapper.readValue(payload, DadosSolicitacaoEmissaoCartao.class);
            Cartao cartao = cartaoRepository.findById(dados.getIdCartao()).orElseThrow();
            ClienteCartao clienteCartao = new ClienteCartao();
            clienteCartao.setCartao(cartao);
            clienteCartao.setCpf(dados.getCpf());
            clienteCartao.setLimite(dados.getLimiteLiberado());

            clienteCartaoRepository.save(clienteCartao);

        } catch (Exception e){
            log.error("Erro ao receber solicitação na emissão do cartão: {}", e.getMessage());
        }
    }
}
