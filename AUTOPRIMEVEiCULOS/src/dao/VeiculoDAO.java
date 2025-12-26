package dao;

import java.io.*;
import java.util.Set;
import model.Veiculo;


public class VeiculoDAO extends GenericDAO<Veiculo> {

    public VeiculoDAO() throws IOException {
        super("veiculo.bin");
    }

    public Veiculo buscarPorId(Integer idVeiculo) throws IOException, ClassNotFoundException {
        Set<Veiculo> veiculos = getObjetos();

        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId().equals(idVeiculo)) {
                return veiculo;
            }
        }
        return null;
    }

    public Veiculo buscarPorPlaca(String placa) throws IOException, ClassNotFoundException {
        Set<Veiculo> veiculos = getObjetos();

        for (Veiculo veiculo : veiculos) {
            if (veiculo.getPlaca().equals(placa)) {
                return veiculo;
            }
        }
        return null;
    }

    public boolean deletarPorId(Integer idVeiculo) throws IOException, ClassNotFoundException {
        Set<Veiculo> veiculos = getObjetos();

        for (Veiculo veiculo : veiculos) {
            if (veiculo.getId().equals(idVeiculo)) {
                return deletar(veiculo);
            }
        }
        return false;
    }

}