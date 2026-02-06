package controller;

import dao.VeiculoDAO;
import model.Veiculo;

import java.util.ArrayList;

public class VeiculoController {
    private ArrayList<Veiculo> veiculos = new ArrayList<>();

    public void cadastrarCarro(Veiculo veiculo) {
        veiculos.add(veiculo);
        System.out.println("Carro cadastrado com sucesso: " + veiculo);
    }

    public void listarCarro() {
        if (veiculos.isEmpty()) {
            System.out.println("Não há carro cadastrado!!");
        } else {
            for (Veiculo veiculo : veiculos) {
                System.out.println("Carros castrados");
                System.out.println(veiculo);
            }
        }

    }

    public Veiculo consultarCarroPorPlaca(String placa) {
        for (Veiculo veiculo : veiculos) {
            if (veiculo.getPlaca().equals(placa)) {
                return veiculo;
            }
        }
        return null;
    }

    public void atualizarStatusCarro(String placa, boolean disponivel) {
        Veiculo veiculo = consultarCarroPorPlaca(placa);
        if (veiculo != null) {
            veiculo.setDisponivel(disponivel);
            System.out.println("Status do carro atualizado: " + veiculo);
        } else {
            System.out.println("Carro  não encontrado!!");
        }
    }

    public void removerCarro(String placa) {
        Veiculo veiculo = consultarCarroPorPlaca(placa);
        if (veiculo != null) {
            veiculos.remove(veiculo);
            System.out.println("Carro excluído com sucesso: " + veiculo);
        } else {
            System.out.println("Carro não encontrado!!");
        }
    }

    public void salvarCarroEmarquivo() {
        VeiculoDAO.salvarCarros(veiculos);
    }

    public void carregarCarrosDoArquivo() {
        this.veiculos = VeiculoDAO.carregarCarros();
    }

}
