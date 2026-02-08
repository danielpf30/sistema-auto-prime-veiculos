package service;

import dao.VeiculoDAO;
import model.Veiculo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class VeiculoService {

    private VeiculoDAO dao;

    // Tabela de Categorias e Preços (Simulando uma regra de negócio de locação ou serviços)
    private static final Map<String, Double> TABELA_CATEGORIAS = new HashMap<>();

    public VeiculoService() {
        try {
            this.dao = new VeiculoDAO();
            inicializarCategorias(); // Preenche as regras de preço quando o serviço inicia
        } catch (Exception e) {
            throw new RuntimeException("Erro ao conectar com o banco de veículos.");
        }
    }

    private void inicializarCategorias() {
        // Exemplo: Categoria e Valor da Diária ou Taxa Base
        TABELA_CATEGORIAS.put("ECONOMICO", 100.00);
        TABELA_CATEGORIAS.put("SEDAN", 150.00);
        TABELA_CATEGORIAS.put("SUV", 250.00);
        TABELA_CATEGORIAS.put("PICKUP", 300.00);
        TABELA_CATEGORIAS.put("MOTO", 70.00);
    }

    // Método para preencher o JComboBox na View
    public String[] getListaCategorias() {
        return TABELA_CATEGORIAS.keySet().toArray(new String[0]);
    }

    public void cadastrar(String placa, String modelo, String marca, String categoria, int ano) throws Exception {

        // Valida se a categoria existe na nossa tabela
        if (categoria == null || !TABELA_CATEGORIAS.containsKey(categoria.toUpperCase())) {
            throw new Exception("Categoria inválida! Escolha uma opção da lista.");
        }

        // Descobre o valor base com base na categoria
        double valorDiaria = TABELA_CATEGORIAS.get(categoria.toUpperCase());

        // Cria o objeto Veiculo (ajuste os parâmetros conforme seu modelo)
        Veiculo novoVeiculo = new Veiculo(
                placa.toUpperCase(),
                modelo,
                marca,
                categoria.toUpperCase(),
                ano,
                valorDiaria // Valor calculado automaticamente
        );

        // Verifica se a placa já existe (Regra de unicidade)
        if (dao.buscarPorPlaca(novoVeiculo.getPlaca()) != null) {
            throw new Exception("Erro: Já existe um veículo cadastrado com esta placa.");
        }

        dao.salvar(novoVeiculo);
    }

    public Set<Veiculo> listarTodos() throws Exception {
        return dao.getObjetos();
    }

    public Veiculo buscarPorPlaca(String placa) throws Exception {
        return dao.buscarPorPlaca(placa);
    }

    public void atualizar(Veiculo veiculo) throws Exception {
        if (dao.buscarPorPlaca(veiculo.getPlaca()) == null) {
            throw new Exception("Erro: Veículo não encontrado para atualização.");
        }

        String catAtual = veiculo.getCategoria().toUpperCase();

        // Atualiza o valor caso a categoria tenha mudado na edição
        if (TABELA_CATEGORIAS.containsKey(catAtual)) {
            double novoValor = TABELA_CATEGORIAS.get(catAtual);
            veiculo.setValorDiaria(novoValor);
        } else {
            throw new Exception("Erro: Categoria inválida na atualização.");
        }

        dao.atualizar(veiculo);
    }

    public void deletar(String placa) throws Exception {
        dao.deletarPorPlaca(placa);
    }
}