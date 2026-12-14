
package br.com.senac.controleacoes.config;

import java.sql.Connection;

public class TesteConexao {

    public static void main(String[] args) {

        System.out.println("Iniciando teste de conexão...");

        try (Connection conexao = Conexao.getConnection()) {

            if (conexao.isValid(5)) {
                System.out.println("CONEXÃO REALIZADA COM SUCESSO!");
                System.out.println("Banco: "
                        + conexao.getCatalog());
            }

        } catch (Exception e) {

            System.out.println("ERRO NA CONEXÃO:");
            e.printStackTrace();
        }
    }
}

