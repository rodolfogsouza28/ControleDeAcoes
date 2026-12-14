package br.com.senac.controleacoes.teste;

import br.com.senac.controleacoes.service.VendaService;
import java.sql.SQLException;

public class TesteVendaService {

    public static void main(String[] args) {

        VendaService service = new VendaService(null);

        System.out.println("Iniciando testes do VendaService...");

        try {
            service.cadastrar(null);

            System.out.println("ERRO: A validação não funcionou.");

        } catch (IllegalArgumentException e) {

            System.out.println("TESTE APROVADO!");
            System.out.println("Mensagem: " + e.getMessage());

        } catch (SQLException e) {

            System.out.println("ERRO DE SQL: " + e.getMessage());
        }
    }
}
