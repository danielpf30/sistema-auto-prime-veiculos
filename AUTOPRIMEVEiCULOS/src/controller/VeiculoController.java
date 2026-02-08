package controller;

import model.Veiculo;
import service.VeiculoService;
import java.util.Set;

public class VeiculoController {

    private VeiculoService service;

    public VeiculoController() {
        this.service = new VeiculoService();
    }

    // Chamado pela View ao clicar no botão de Salvar/Cadastrar
    public void cadastrar(String placa, String modelo, String marca, String categoria, int ano) throws Exception {
        // O Controller apenas repassa para o Service, que contém a lógica de preços
        service.cadastrar(placa, modelo, marca, categoria, ano);
    }

    // Chamado pela View ao clicar no botão de Atualizar/Editar
    public void atualizar(Veiculo veiculo) throws Exception {
        service.atualizar(veiculo);
    }

    // Chamado para excluir um veículo, geralmente passando a Placa (que é o ID)
    public void deletar(String placa) throws Exception {
        service.deletar(placa);
    }

    // Busca um veículo específico para carregar nos campos da tela
    public Veiculo buscarPorPlaca(String placa) throws Exception {
        return service.buscarPorPlaca(placa);
    }

    // Retorna todos os veículos para preencher uma JTable, por exemplo
    public Set<Veiculo> listarTodos() throws Exception {
        return service.listarTodos();
    }

    // A View chama isso para preencher o JComboBox de Categorias (SUV, Sedan, etc)
    public String[] getListaCategorias() {
        return service.getListaCategorias();
    }
}