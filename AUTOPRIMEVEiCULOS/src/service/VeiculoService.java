package service;

import dao.VeiculoDAO;
import model.Veiculo;
import java.util.Set;
import java.util.HashSet;

public class VeiculoService {

    private VeiculoDAO dao;

    public VeiculoService() {
        try {
            this.dao = new VeiculoDAO();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao conectar com o banco de veículos.");
        }
    }

    // CADASTRO
    public void cadastrar(String placa, String modelo, String marca, int ano, double preco, String cor) throws Exception {

        // Validações de Negócio
        if (preco <= 0) {
            throw new Exception("Erro: O preço do veículo deve ser maior que zero.");
        }

        if (ano < 1900 || ano > 2027) {
            throw new Exception("Erro: Ano do veículo inválido.");
        }

        // Criação do Objeto
        boolean disponivel = true;
        Veiculo novoVeiculo = new Veiculo(
                placa,
                marca,
                modelo,
                ano,
                preco,
                cor
        );

        // Garante que nasce disponível
        novoVeiculo.setDisponivel(true);

        //  Verifica Duplicidade
        if (dao.buscarPorPlaca(novoVeiculo.getPlaca()) != null) {
            throw new Exception("Erro: Já existe um veículo com esta placa.");
        }

        dao.salvar(novoVeiculo);
    }

    //  LEITURA

    public Set<Veiculo> listarTodos() throws Exception {
        return dao.getObjetos();
    }

    // Filtra apenas carros disponíveis para a Venda
    public Set<Veiculo> listarDisponiveis() throws Exception {
        Set<Veiculo> todos = dao.getObjetos();
        Set<Veiculo> disponiveis = new HashSet<>();

        if (todos != null) {
            for (Veiculo v : todos) {
                if (v.isDisponivel()) {
                    disponiveis.add(v);
                }
            }
        }
        return disponiveis;
    }

    public Veiculo buscarPorPlaca(String placa) throws Exception {
        if (placa == null || placa.isEmpty()) return null;
        return dao.buscarPorPlaca(placa.toUpperCase());
    }

    // ATUALIZAÇÃO
    public void atualizar(Veiculo veiculo) throws Exception {
        if (dao.buscarPorPlaca(veiculo.getPlaca()) == null) {
            throw new Exception("Erro: Veículo não encontrado para atualização.");
        }
        dao.atualizar(veiculo);
    }

    //  MÉTODO: TROCAR STATUS
    public String trocarStatus(String placa) throws Exception {
        Veiculo v = dao.buscarPorPlaca(placa);
        if (v == null) {
            throw new Exception("Veículo não encontrado.");
        }

        // Inverte o valor (Se era True vira False, se era False vira True)
        v.setDisponivel(!v.isDisponivel());
        dao.atualizar(v);

        // Retorna uma mensagem para a tela saber o que aconteceu
        return v.isDisponivel() ? "Veículo agora está DISPONÍVEL!" : "Veículo marcado como VENDIDO!";
    }

    // EXCLUSÃO
    public void deletar(String placa) throws Exception {
        dao.deletarPorPlaca(placa);
    }
}