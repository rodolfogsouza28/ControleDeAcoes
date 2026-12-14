package br.com.senac.controleacoes.teste;

import br.com.senac.controleacoes.model.Acao;
import br.com.senac.controleacoes.service.AcaoService;
import java.sql.SQLException;

public class TesteAcaoService {

    public static void main(String[] args) {

        AcaoService service = new AcaoService(null);

        System.out.println("Testando validação do nome...");

        Acao acao = new Acao();
        acao.setTicker("PETR4");
        acao.setNome("");

        try {
            service.cadastrar(acao);

            System.out.println("ERRO: A validação não funcionou.");

        } catch (IllegalArgumentException e) {

            System.out.println("TESTE APROVADO!");
            System.out.println("Mensagem: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("ERRO DE SQL: " + e.getMessage());
        }
    }
}