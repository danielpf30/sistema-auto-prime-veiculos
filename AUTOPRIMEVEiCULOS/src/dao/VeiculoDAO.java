package dao;

import java.io.*;
import model.Veiculo;
import java.util.ArrayList;

public class VeiculoDAO {

    public static void salvarCarros(ArrayList<Veiculo> veiculos) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("carros.txt"))) {
            for (Veiculo veiculo : veiculos) {
                writer.write(veiculo.getId() + "," +
                        veiculo.getMarca() + "," +
                        veiculo.getModelo() + "," +
                        veiculo.getPlaca() + "," +
                        veiculo.getAno() + "," +
                        veiculo.isDisponivel());
                writer.newLine(); // separa cada carro em uma linha
            }
            System.out.println("Carros salvos com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar carros: " + e.getMessage());
        }
    }

    public static ArrayList<Veiculo> carregarCarros() {
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        File arquivo = new File("carros.txt");
        if (!arquivo.exists()) {
            System.out.println("Arquivo 'carros.txt' não encontrado.");
            return veiculos;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader("carros.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length != 6) {
                    System.out.println("Formato inválido na linha: " + line);
                    continue;
                }
                try {
                    String id = data[0];
                    String marca = data[1];
                    String modelo = data[2];
                    String placa = data[3];
                    String ano = data[4];
                    boolean disponivel = Boolean.parseBoolean(data[5]);

                    veiculos.add(new Veiculo(id, marca, modelo, placa, ano, disponivel));
                } catch (Exception e) {
                    System.out.println("Erro ao processar a linha: " + line + " --- " + e.getMessage());
                }
            }
            System.out.println("Carros carregados com sucesso!");
        } catch (IOException e) {
            System.out.println("Erro ao carregar carros: " + e.getMessage());
        }

        return veiculos;
    }
}