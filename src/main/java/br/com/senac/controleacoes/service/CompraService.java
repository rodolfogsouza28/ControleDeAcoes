
package br.com.senac.controleacoes.service;

import br.com.senac.controleacoes.dao.CompraDAO;
import br.com.senac.controleacoes.model.Compra;
import br.com.senac.controleacoes.repository.CompraRepositorio;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CompraService {

    private final CompraRepositorio compraRepositorio;

    public CompraService() {
        this.compraRepositorio = new CompraDAO();
    }

    public CompraService(CompraRepositorio compraRepositorio) {
        this.compraRepositorio = compraRepositorio;
    }

    public void cadastrar(Compra compra) throws SQLException {

    validarCompra(compra);

    boolean cadastrada = compraRepositorio.cadastrar(compra);

    if (!cadastrada) {
        throw new SQLException(
                "Não foi possível cadastrar a compra.");
    }
}

    public Optional<Compra> buscarPorId(Integer id) throws SQLException {

    if (id == null || id <= 0) {
        throw new IllegalArgumentException(
                "Informe um ID de compra válido.");
    }

    return compraRepositorio.buscarPorId(id);
}

    public List<Compra> listar() throws SQLException {
        return compraRepositorio.listar();
    }

    private void validarCompra(Compra compra) {

        if (compra == null) {
            throw new IllegalArgumentException(
                "A compra não pode ser nula."
            );
        }

        if (compra.getQuantidade() == null
                || compra.getQuantidade() <= 0) {
            throw new IllegalArgumentException(
                "A quantidade deve ser maior que zero."
            );
        }

        if (compra.getValor() == null
                || compra.getValor() <= 0) {
            throw new IllegalArgumentException(
                "O valor unitário deve ser maior que zero."
            );
        }

        if (compra.getCusto() == null
                || compra.getCusto() < 0) {
            throw new IllegalArgumentException(
                "O custo não pode ser negativo."
            );
        }

        if (compra.getData() == null) {
            throw new IllegalArgumentException(
                "A data da compra é obrigatória."
            );
        }

        if (compra.getTickerAcao() == null
                || compra.getTickerAcao().isBlank()) {
            throw new IllegalArgumentException(
                "O ticker da ação é obrigatório."
            );
        }
    }
}
