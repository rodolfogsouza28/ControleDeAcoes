
package br.com.senac.controleacoes.model;

import java.util.Date;

public class Compra {

    private Integer id;
    private Integer quantidade;
    private Double valor;
    private Double custo;
    private Date data;
    private String tickerAcao;

    public Compra() {
    }

    public Compra(Integer id, Integer quantidade, Double valor,
                  Double custo, Date data, String tickerAcao) {
        this.id = id;
        this.quantidade = quantidade;
        this.valor = valor;
        this.custo = custo;
        this.data = data;
        this.tickerAcao = tickerAcao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Double getCusto() {
        return custo;
    }

    public void setCusto(Double custo) {
        this.custo = custo;
    }

    public Date getData() {
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public String getTickerAcao() {
        return tickerAcao;
    }

    public void setTickerAcao(String tickerAcao) {
        this.tickerAcao = tickerAcao;
    }
}

