package br.com.senac.controleacoes.teste;

import br.com.senac.controleacoes.model.Compra;
import br.com.senac.controleacoes.service.CompraService;
import java.sql.SQLException;

public class TesteCompraService {

    public static void main(String[] args) {

        CompraService service = new CompraService(null);

        System.out.println("Testando validação do custo...");

        Compra compra = new Compra();
        compra.setQuantidade(10);
        compra.setValor(10.0);
        compra.setCusto(-1.0);

        try {
            service.cadastrar(compra);

            System.out.println("ERRO: A validação não funcionou.");

        } catch (IllegalArgumentException e) {

            System.out.println("TESTE APROVADO!");
            System.out.println("Mensagem: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("ERRO DE SQL: " + e.getMessage());
        }
    }
}