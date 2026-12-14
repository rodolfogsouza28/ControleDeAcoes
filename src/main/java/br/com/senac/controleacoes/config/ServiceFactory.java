package br.com.senac.controleacoes.config;

import br.com.senac.controleacoes.dao.AcaoDAO;
import br.com.senac.controleacoes.dao.CompraDAO;
import br.com.senac.controleacoes.dao.VendaDAO;
import br.com.senac.controleacoes.service.AcaoService;
import br.com.senac.controleacoes.service.CompraService;
import br.com.senac.controleacoes.service.VendaService;

public class ServiceFactory {

    public static AcaoService criarAcaoService() {
        return new AcaoService(new AcaoDAO());
    }

    public static CompraService criarCompraService() {
        return new CompraService(new CompraDAO());
    }

    public static VendaService criarVendaService() {
        return new VendaService(new VendaDAO());
    }
}
