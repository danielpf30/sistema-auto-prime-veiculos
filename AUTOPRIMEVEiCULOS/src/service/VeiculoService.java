package service;

import dao.VeiculoDAO;
import model.Veiculo;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class VeiculoService {

    private VeiculoDAO dao;
    private static final Map<String, Double> TABELA_CATEGORIAS = new HashMap<>();

    public VeiculoService() {
        try {
            this.dao = new VeiculoDAO();
            inicializarCategorias();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao conectar com o banco de veículos.");
        }
    }

    private void inicializarCategorias() {
        TABELA_CATEGORIAS.put("ECONOMICO", 100.00);
        TABELA_CATEGORIAS.put("SEDAN", 150.00);
        TABELA_CATEGORIAS.put("SUV", 250.00);
        TABELA_CATEGORIAS.put("PICKUP", 300.00);
        TABELA_CATEGORIAS.put("MOTO", 70.00);
    }

    public String[] getListaCategorias() {
        return TABELA_CATEGORIAS.keySet().toArray(new String[0]);
    }

    public void cadastrar(String placa, String modelo, String marca, String categoria, int ano) throws Exception {

        if (categoria == null || !TABELA_CATEGORIAS.containsKey(categoria.toUpperCase())) {
            throw new Exception("Categoria inválida!");
        }

        double precoCalculado = TABELA_CATEGORIAS.get(categoria.toUpperCase());

        // ORDEM EXATA EXIGIDA PELO SEU CONSTRUTOR (image_88a842.png):
        // 1. marca (String), 2. modelo (String), 3. preco (double), 4. ano (int), 5. placa (String)
        Veiculo novoVeiculo = new Veiculo(
                marca,
                modelo,
                precoCalculado,
                ano,
                placa.toUpperCase()
        );

        // Como o construtor só aceita 5, definimos o 6º atributo (boolean) via setter
        novoVeiculo.setDisponivel(true);

        if (dao.buscarPorPlaca(novoVeiculo.getPlaca()) != null) {
            throw new Exception("Erro: Já existe um veículo com esta placa.");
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
        dao.atualizar(veiculo);
    }

    public void deletar(String placa) throws Exception {
        dao.deletarPorPlaca(placa);
    }

    public void alterarDisponibilidade(String placa, boolean status) throws Exception {
        Veiculo v = dao.buscarPorPlaca(placa);
        if (v != null) {
            v.setDisponivel(status);
            dao.atualizar(v);
        }
    }
}