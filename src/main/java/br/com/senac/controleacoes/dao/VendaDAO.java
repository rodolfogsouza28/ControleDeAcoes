
package br.com.senac.controleacoes.dao;

import br.com.senac.controleacoes.config.Conexao;
import br.com.senac.controleacoes.model.Venda;
import br.com.senac.controleacoes.repository.VendaRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class VendaDAO implements VendaRepositorio {

    @Override
    public void cadastrar(Venda venda) throws SQLException {

    String sql = """
        INSERT INTO vendas
        (quantidade, valor_unitario, custo, data, ticker_acao)
        VALUES (?, ?, ?, ?, ?)
    """;

    try (Connection conexao = Conexao.getConnection();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setInt(1, venda.getQuantidade());
        stmt.setDouble(2, venda.getValor());
        stmt.setDouble(3, venda.getCusto());
        stmt.setDate(4, new java.sql.Date(venda.getData().getTime()));
        stmt.setString(5, venda.getTickerAcao());

        int linhasAfetadas = stmt.executeUpdate();

        if (linhasAfetadas != 1) {
            throw new SQLException(
                    "Não foi possível cadastrar a venda.");
        }
    }
}
    
    @Override
    public Optional<Venda> buscarPorId(Integer id) throws SQLException {

        String sql = "SELECT * FROM vendas WHERE idVenda = ?";

        try (Connection conexao = Conexao.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapearVenda(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Venda> listar() throws SQLException {

        String sql = "SELECT * FROM vendas";
        List<Venda> vendas = new ArrayList<>();

        try (Connection conexao = Conexao.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                vendas.add(mapearVenda(rs));
            }
        }

        return vendas;
    }

    private Venda mapearVenda(ResultSet rs) throws SQLException {

        Venda venda = new Venda();

        venda.setId(rs.getInt("idVenda"));
        venda.setQuantidade(rs.getInt("quantidade"));
        venda.setValor(rs.getDouble("valor_unitario"));
        venda.setCusto(rs.getDouble("custo"));
        venda.setData(rs.getDate("data"));
        venda.setTickerAcao(rs.getString("ticker_acao"));

        return venda;
    }
}
