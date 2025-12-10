package CadastroCarro;

import Veiculo.Carro;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Lista de carros
        ArrayList<Carro> carros = new ArrayList<>();

        // Criando alguns carros de exemplo
        carros.add(new Carro("1", "Toyota", "Corolla", "ABC-1234", "2020", true));
        carros.add(new Carro("2", "Honda", "Civic", "XYZ-5678", "2019", false));
        carros.add(new Carro("3", "Ford", "Fiesta", "JKL-9012", "2018", true));

        // Salvando no arquivo
        CarroDatabase.salvarCarros(carros);

        // Carregando do arquivo
        ArrayList<Carro> carrosCarregados = CarroDatabase.carregarCarros();

        // Exibindo os carros carregados
        System.out.println("\nLista de carros carregados do arquivo:");
        for (Carro c : carrosCarregados) {
            System.out.println(c.getId() + " - " + c.getMarca() + " " + c.getModelo() +
                    " | Placa: " + c.getPlaca() +
                    " | Ano: " + c.getAno() +
                    " | Disponível: " + c.isDisponivel());
        }
    }
}