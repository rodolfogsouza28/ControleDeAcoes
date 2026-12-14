
package br.com.senac.controleacoes.dao;

import br.com.senac.controleacoes.config.Conexao;
import br.com.senac.controleacoes.model.Compra;
import br.com.senac.controleacoes.repository.CompraRepositorio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CompraDAO implements CompraRepositorio{

    @Override
    public boolean cadastrar(Compra compra) throws SQLException {

    String sql = """
        INSERT INTO compras
        (quantidade, valor_unitario, custo, data, ticker_acao)
        VALUES (?, ?, ?, ?, ?)
    """;

    try (Connection conexao = Conexao.getConnection();
         PreparedStatement stmt = conexao.prepareStatement(sql)) {

        stmt.setInt(1, compra.getQuantidade());
        stmt.setDouble(2, compra.getValor());
        stmt.setDouble(3, compra.getCusto());
        stmt.setDate(4, new java.sql.Date(compra.getData().getTime()));
        stmt.setString(5, compra.getTickerAcao());

        int linhasAfetadas = stmt.executeUpdate();

        return linhasAfetadas == 1;
    }
}

    @Override
    public Optional<Compra> buscarPorId(Integer id)
            throws SQLException {

        String sql = "SELECT * FROM compras WHERE idCompra = ?";

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return Optional.of(mapearCompra(rs));
                }
            }
        }

        return Optional.empty();
    }

    @Override
    public List<Compra> listar() throws SQLException {

        String sql = "SELECT * FROM compras";

        List<Compra> compras = new ArrayList<>();

        try (Connection conn = Conexao.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                compras.add(mapearCompra(rs));
            }
        }

        return compras;
    }

    private Compra mapearCompra(ResultSet rs)
            throws SQLException {

        Compra compra = new Compra();

        compra.setId(rs.getInt("idCompra"));
        compra.setQuantidade(rs.getInt("quantidade"));
        compra.setValor(rs.getDouble("valor_unitario"));
        compra.setCusto(rs.getDouble("custo"));
        compra.setData(rs.getDate("data"));
        compra.setTickerAcao(rs.getString("ticker_acao"));

        return compra;
    }
}
