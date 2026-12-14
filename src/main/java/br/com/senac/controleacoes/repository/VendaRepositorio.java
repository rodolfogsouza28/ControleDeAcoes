
package br.com.senac.controleacoes.repository;

import br.com.senac.controleacoes.model.Venda;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface VendaRepositorio {

    void cadastrar(Venda venda) throws SQLException;

    Optional<Venda> buscarPorId(Integer id)
            throws SQLException;

    List<Venda> listar() throws SQLException;
}

