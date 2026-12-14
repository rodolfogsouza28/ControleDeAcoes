package br.com.senac.controleacoes.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    public static Connection getConnection()
            throws SQLException {

        String usuario = DatabaseConfig.getUsuario();
        String senha = DatabaseConfig.getSenha();
        String url = DatabaseConfig.getUrl();

        if (usuario == null || senha == null) {
            throw new SQLException(
                "Configure DB_USER e DB_PASSWORD."
            );
        }

        return DriverManager.getConnection(
                url, usuario, senha
        );
    }
}
