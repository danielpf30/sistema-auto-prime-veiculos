package dao;

import java.io.*;
import java.util.ArrayList;
import java.util.Set;
import model.Veiculo;


public class VeiculoDAO extends GenericDAO<Veiculo> {

    public VeiculoDAO() throws IOException {
        super("veiculo.bin");
    }

    public static ArrayList<Veiculo> carregarCarros() {
        System.out.println("busca ok");

        return null;
    }

    public static void salvarCarros(ArrayList<Veiculo> veiculos) {

        System.out.println("busca ok");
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

    public boolean deletarPorPlaca(String placa) throws IOException, ClassNotFoundException {
        Veiculo veiculoEncontrado= buscarPorPlaca(placa);

        if (veiculoEncontrado != null){
                return deletar(veiculoEncontrado);
            }
        return false;
    }

}