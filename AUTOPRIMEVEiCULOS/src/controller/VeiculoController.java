package controller;

import model.Veiculo;
import service.VeiculoService;
import java.util.Set;

public class VeiculoController {

    private VeiculoService service;

    public VeiculoController() {
        this.service = new VeiculoService();
    }

    // O ERRO GERALMENTE DÁ AQUI:
    // Confira se tem EXATAMENTE esses 6 parâmetros nesta ordem
    public void cadastrar(String placa, String modelo, String marca, int ano, double preco, String cor) throws Exception {
        service.cadastrar(placa, modelo, marca, ano, preco, cor);
    }

    public void atualizar(Veiculo veiculo) throws Exception {
        service.atualizar(veiculo);
    }

    public void deletar(String placa) throws Exception {
        service.deletar(placa);
    }

    public Veiculo buscarPorPlaca(String placa) throws Exception {
        return service.buscarPorPlaca(placa);
    }

    public Set<Veiculo> listarTodos() throws Exception {
        return service.listarTodos();
    }

    public Set<Veiculo> listarDisponiveis() throws Exception {
        return service.listarDisponiveis();
    }

    // Chama o serviço para inverter o status
    public String trocarStatus(String placa) throws Exception {
        return service.trocarStatus(placa);
    }
}