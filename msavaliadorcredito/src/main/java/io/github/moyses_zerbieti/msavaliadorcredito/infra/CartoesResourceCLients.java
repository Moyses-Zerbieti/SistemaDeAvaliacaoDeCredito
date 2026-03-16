    package io.github.moyses_zerbieti.msavaliadorcredito.infra;

    import io.github.moyses_zerbieti.msavaliadorcredito.model.Cartao;
    import io.github.moyses_zerbieti.msavaliadorcredito.model.CartaoCLiente;
    import org.springframework.cloud.openfeign.FeignClient;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;

    import java.util.List;

    @FeignClient(value = "mscartoes", path = "/cartoes")
    public interface CartoesResourceCLients {

        @GetMapping("cpf/{cpf}")
        ResponseEntity<List<CartaoCLiente>> getCartoesByCliente(@PathVariable String cpf);

        @GetMapping("/{renda}")
        ResponseEntity<List<Cartao>> obterCartoesRendaAte(@PathVariable Long renda);

    }
