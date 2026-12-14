package br.com.senac.controleacoes.config;

public class DatabaseConfig {

    public static String getUrl() {
        return "jdbc:mysql://localhost:3306/bolsadevalores";
    }

    public static String getUsuario() {
        return System.getenv("DB_USER");
    }

    public static String getSenha() {
        return System.getenv("DB_PASSWORD");
    }
}
