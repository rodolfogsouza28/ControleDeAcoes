
package br.com.senac.controleacoes.repository;

import br.com.senac.controleacoes.model.Compra;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CompraRepositorio {

    boolean cadastrar(Compra compra) throws SQLException;

    Optional<Compra> buscarPorId(Integer id)
            throws SQLException;

    List<Compra> listar() throws SQLException;
}
