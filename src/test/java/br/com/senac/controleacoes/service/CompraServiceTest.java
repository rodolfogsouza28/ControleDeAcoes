
package br.com.senac.controleacoes.service;

import br.com.senac.controleacoes.model.Compra;
import java.sql.SQLException;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompraServiceTest {

    @Test
    void deveRejeitarCompraComQuantidadeZero() {

        CompraService service = new CompraService();

        Compra compra = new Compra();
        compra.setQuantidade(0);

        assertThrows(IllegalArgumentException.class, () -> {
    service.cadastrar(compra);
});
    }
}

