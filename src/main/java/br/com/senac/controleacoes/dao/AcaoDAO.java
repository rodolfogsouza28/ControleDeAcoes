
package br.com.senac.controleacoes.dao;

import br.com.senac.controleacoes.config.Conexao;
import br.com.senac.controleacoes.model.Acao;
import br.com.senac.controleacoes.repository.AcaoRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AcaoDAO implements AcaoRepositorio{

    @Override
    public boolean cadastrar(Acao acao) throws SQLException {

    String sql = """
        INSERT INTO acoes (ticker, cnpj, nome)
        VALUES (?, ?, ?)
    """;

    try (Connection conn = Conexao.getConnection();
         PreparedStatement ps = conn.prepareStatement(sql)) {

        ps.setString(1, acao.getTicker());
        ps.setString(2, acao.getCnpj());
        ps.setString(3, acao.getNome());

        int linhasAfetadas = ps.executeUpdate();

        return linhasAfetadas == 1;
    }
}

    @Override
    public Optional<Acao> pesquisar(String ticker)
            throws SQLException {

        String sql = "SELECT ticker, cnpj, nome "
                   + "FROM acoes WHERE ticker = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ticker);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Acao acao = new Acao();

                    acao.setTicker(rs.getString("ticker"));
                    acao.setCnpj(rs.getString("cnpj"));
                    acao.setNome(rs.getString("nome"));

                    return Optional.of(acao);
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Acao> listar() throws SQLException {

        String sql = "SELECT ticker, cnpj, nome FROM acoes";

        List<Acao> lista = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Acao acao = new Acao();

                acao.setTicker(rs.getString("ticker"));
                acao.setCnpj(rs.getString("cnpj"));
                acao.setNome(rs.getString("nome"));

                lista.add(acao);
            }
        }

        return lista;
    }

    @Override
    public boolean editar(Acao acao) throws SQLException {

        String sql = "UPDATE acoes SET nome = ?, cnpj = ? "
                   + "WHERE ticker = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, acao.getNome());
            ps.setString(2, acao.getCnpj());
            ps.setString(3, acao.getTicker());

            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean excluir(String ticker) throws SQLException {

        String sql = "DELETE FROM acoes WHERE ticker = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, ticker);

            return ps.executeUpdate() > 0;
        }
    }
}
