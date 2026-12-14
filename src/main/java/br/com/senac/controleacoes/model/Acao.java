
package br.com.senac.controleacoes.model;

public class Acao {

    private String ticker;
    private String cnpj;
    private String nome;

    public Acao() {
    }

    public Acao(String ticker, String cnpj, String nome) {
        this.ticker = ticker;
        this.cnpj = cnpj;
        this.nome = nome;
    }

    public String getTicker() {
        return ticker;
    }

    public void setTicker(String ticker) {
        this.ticker = ticker;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
