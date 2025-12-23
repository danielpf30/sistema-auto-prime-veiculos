import dao.VeiculoDAO;
import model.Veiculo;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Lista de carros
        ArrayList<Veiculo> veiculos = new ArrayList<>();

        // Criando alguns carros de exemplo
        veiculos.add(new Veiculo("1", "Toyota", "Corolla", "ABC-1234", "2020", true));
        veiculos.add(new Veiculo("2", "Honda", "Civic", "XYZ-5678", "2019", false));
        veiculos.add(new Veiculo("3", "Ford", "Fiesta", "JKL-9012", "2018", true));

        // Salvando no arquivo
        VeiculoDAO.salvarCarros(veiculos);

        // Carregando do arquivo
        ArrayList<Veiculo> carrosCarregados = VeiculoDAO.carregarCarros();

        // Exibindo os carros carregados
        System.out.println("\nLista de carros carregados do arquivo:");
        for (Veiculo c : carrosCarregados) {
            System.out.println(c.getId() + " - " + c.getMarca() + " " + c.getModelo() +
                    " | Placa: " + c.getPlaca() +
                    " | Ano: " + c.getAno() +
                    " | Disponível: " + c.isDisponivel());
        }
    }
}