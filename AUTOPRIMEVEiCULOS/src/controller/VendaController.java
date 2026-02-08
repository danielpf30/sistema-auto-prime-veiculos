package controller;

import model.Venda;
import service.VendaService;
import java.util.Set;

public class VendaController {

    private VendaService service;

    public VendaController() {
        this.service = new VendaService();
    }

    public void registrarVenda(String placa, String cpfCliente, String cpfVendedor, double valor) throws Exception {
        service.registrarVenda(placa, cpfCliente, cpfVendedor, valor);
    }

    public Set<Venda> listarVendas() throws Exception {
        return service.listarVendas();
    }
}