
package br.com.senac.controleacoes.service;

import br.com.senac.controleacoes.dao.VendaDAO;
import br.com.senac.controleacoes.model.Venda;
import br.com.senac.controleacoes.repository.VendaRepositorio;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class VendaService {

    private final VendaRepositorio vendaRepositorio;

    public VendaService() {
        this.vendaRepositorio = new VendaDAO();
    }

    public VendaService(VendaRepositorio vendaRepositorio) {
        this.vendaRepositorio = vendaRepositorio;
    }

    public void cadastrar(Venda venda) throws SQLException {

    validarVenda(venda);

    vendaRepositorio.cadastrar(venda);
}

    public Optional<Venda> buscarPorId(Integer id) throws SQLException {

    if (id == null || id <= 0) {
        throw new IllegalArgumentException(
                "Informe um ID de venda válido.");
    }

    return vendaRepositorio.buscarPorId(id);
}

    public List<Venda> listar() throws SQLException {
        return vendaRepositorio.listar();
    }

    private void validarVenda(Venda venda) {

        if (venda == null) {
            throw new IllegalArgumentException(
                "A venda não pode ser nula."
            );
        }

        if (venda.getQuantidade() == null
                || venda.getQuantidade() <= 0) {
            throw new IllegalArgumentException(
                "A quantidade deve ser maior que zero."
            );
        }

        if (venda.getValor() == null
                || venda.getValor() <= 0) {
            throw new IllegalArgumentException(
                "O valor unitário deve ser maior que zero."
            );
        }

        if (venda.getCusto() == null
                || venda.getCusto() < 0) {
            throw new IllegalArgumentException(
                "O custo não pode ser negativo."
            );
        }

        if (venda.getData() == null) {
            throw new IllegalArgumentException(
                "A data da venda é obrigatória."
            );
        }

        if (venda.getTickerAcao() == null
                || venda.getTickerAcao().isBlank()) {
            throw new IllegalArgumentException(
                "O ticker da ação é obrigatório."
            );
        }
    }
}
