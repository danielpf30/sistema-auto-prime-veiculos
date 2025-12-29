package view;

import dao.VeiculoDAO;
import model.Veiculo;

import java.io.IOException;
import java.util.Scanner;

public class MenuVeiculo {
    // Adicionar Veículo
    public static void adicionarVeiculo(Scanner scanner, VeiculoDAO veiculoDao) throws IOException, ClassNotFoundException {
        System.out.print("Digite a marca do veículo: ");
        String marcaVeiculo = scanner.nextLine();

        System.out.print("Digite o modelo do veículo: ");
        String modeloVeiculo = scanner.nextLine();

        System.out.print("Digite o ano do veículo: ");
        int anoVeiculo = Integer.parseInt(scanner.nextLine());

        System.out.print("Digite a placa do veículo: ");
        String placaVeiculo = scanner.nextLine();

        Veiculo v1 = new Veiculo(marcaVeiculo, modeloVeiculo, anoVeiculo, placaVeiculo);

        if (veiculoDao.salvar(v1)) {
            System.out.println("Sucesso: Veículo salvo.");
        } else {
            System.out.println("Aviso: Veículo já existia.");
        }
    }

    // Remover Veículo
    public static void removerVeiculo(Scanner scanner, VeiculoDAO veiculoDao) throws IOException, ClassNotFoundException {
        System.out.print("Digite a placa do veículo a ser removido: ");
        String placaVeiculo = scanner.nextLine();

        Veiculo v1 = veiculoDao.buscarPorPlaca(placaVeiculo); // Método de busca por placa

        if (v1 != null) {
            if (veiculoDao.deletar(v1)) {
                System.out.println("Sucesso: Veículo removido.");
            } else {
                System.out.println("Erro ao remover veículo.");
            }
        } else {
            System.out.println("Veículo não encontrado.");
        }
    }

    // Menu de Veículo
    public static void menuVeiculo(Scanner scanner) throws IOException, ClassNotFoundException {
        VeiculoDAO veiculoDao = new VeiculoDAO();
        boolean sairVeiculo = false;

        while (!sairVeiculo) {
            System.out.println("\n=== MENU VEÍCULO ===");
            System.out.println("1 - Adicionar um Veículo");
            System.out.println("2 - Remover um Veículo");
            System.out.println("3 - Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            int opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    adicionarVeiculo(scanner, veiculoDao);
                    break;
                case 2:
                    removerVeiculo(scanner, veiculoDao);
                    break;
                case 3:
                    sairVeiculo = true;
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        }
    }
}
