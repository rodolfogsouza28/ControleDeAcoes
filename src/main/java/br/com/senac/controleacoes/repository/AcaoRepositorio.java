
package br.com.senac.controleacoes.repository;

import br.com.senac.controleacoes.model.Acao;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface AcaoRepositorio {

    boolean cadastrar(Acao acao) throws SQLException;

    Optional<Acao> pesquisar(String ticker)
            throws SQLException;

    List<Acao> listar() throws SQLException;

    boolean editar(Acao acao) throws SQLException;

    boolean excluir(String ticker) throws SQLException;
}
