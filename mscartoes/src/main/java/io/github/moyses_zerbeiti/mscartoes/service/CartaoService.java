package io.github.moyses_zerbeiti.mscartoes.service;

import io.github.moyses_zerbeiti.mscartoes.model.Cartao;
import io.github.moyses_zerbeiti.mscartoes.repository.CartaoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class CartaoService {

    private final CartaoRepository repository;

    public CartaoService(CartaoRepository repository){
        this.repository = repository;
    }

    @Transactional
    public Cartao salvarCartao(Cartao cartao){
        return  repository.save(cartao);
    }

    @Transactional
    public List<Cartao> obterCartoesRendaMenorIgual(Long renda){
        var rendaBigDecimal = BigDecimal.valueOf(renda);
        return repository.findByRendaLessThanEqual(rendaBigDecimal);
    }
}
