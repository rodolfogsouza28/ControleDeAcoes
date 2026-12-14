
package br.com.senac.controleacoes.service;

import br.com.senac.controleacoes.dao.AcaoDAO;
import br.com.senac.controleacoes.model.Acao;
import br.com.senac.controleacoes.repository.AcaoRepositorio;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class AcaoService {

    private final AcaoRepositorio acaoRepositorio;

    public AcaoService() {
        this.acaoRepositorio = new AcaoDAO();
    }

    public AcaoService(AcaoRepositorio acaoRepositorio) {
        this.acaoRepositorio = acaoRepositorio;
    }

    public void cadastrar(Acao acao) throws SQLException {

    if (acao == null) {
        throw new IllegalArgumentException(
                "A ação não pode ser nula.");
    }

    if (acao.getTicker() == null
            || acao.getTicker().isBlank()) {
        throw new IllegalArgumentException(
                "O ticker é obrigatório.");
    }

    if (acao.getNome() == null
            || acao.getNome().isBlank()) {
        throw new IllegalArgumentException(
                "O nome da ação é obrigatório.");
    }

    boolean cadastrada = acaoRepositorio.cadastrar(acao);

    if (!cadastrada) {
        throw new SQLException(
                "Não foi possível cadastrar a ação.");
    }
}

    public Optional<Acao> pesquisar(String ticker)
            throws SQLException {

        if (ticker == null || ticker.isBlank()) {
            throw new IllegalArgumentException(
                "Informe o ticker para pesquisar."
            );
        }

        return acaoRepositorio.pesquisar(ticker.trim());
    }

    public List<Acao> listar() throws SQLException {
        return acaoRepositorio.listar();
    }

   public void editar(Acao acao) throws SQLException {

    if (acao == null
            || acao.getTicker() == null
            || acao.getTicker().isBlank()) {

        throw new IllegalArgumentException(
                "Informe uma ação válida para edição.");
    }

    if (acao.getNome() == null
            || acao.getNome().isBlank()) {

        throw new IllegalArgumentException(
                "O nome da ação é obrigatório.");
    }

    boolean editada = acaoRepositorio.editar(acao);

    if (!editada) {
        throw new SQLException(
                "Não foi possível editar a ação.");
    }
}

    public void excluir(String ticker) throws SQLException {

    if (ticker == null || ticker.isBlank()) {
        throw new IllegalArgumentException(
                "Informe o ticker para excluir.");
    }

    boolean excluida = acaoRepositorio.excluir(ticker.trim());

    if (!excluida) {
        throw new SQLException(
                "Não foi possível excluir a ação.");
    }
}
}
