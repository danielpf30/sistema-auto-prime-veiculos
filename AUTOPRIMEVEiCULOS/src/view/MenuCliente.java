package view;

import dao.ClienteDAO;
import model.Cliente;

import java.io.IOException;
import java.util.Scanner;

public class MenuCliente {


    // Função de Adicionar Cliente
    public static void adicionarCliente(Scanner scanner, ClienteDAO clienteDao) throws IOException, ClassNotFoundException {
        System.out.print("Digite o CPF do cliente: ");
        String cpfCliente = scanner.nextLine();

        System.out.print("Digite o nome do cliente: ");
        String nomeCliente = scanner.nextLine();

        System.out.print("Digite o telefone do cliente: ");
        String telefoneCliente = scanner.nextLine();

        System.out.print("Digite o email do cliente: ");
        String emailCliente = scanner.nextLine();

        Cliente c1 = new Cliente(cpfCliente, nomeCliente, telefoneCliente, emailCliente);

        if (clienteDao.salvar(c1)) {
            System.out.println("Sucesso: Cliente salvo.");
        } else {
            System.out.println("Aviso: Cliente já existia.");
        }
    }

    // Função de Remover Cliente
    public static void removerCliente(Scanner scanner, ClienteDAO clienteDao) throws IOException, ClassNotFoundException {
        System.out.print("Digite o CPF do cliente a ser removido: ");
        String cpfCliente = scanner.nextLine();

        Cliente c1 = clienteDao.buscarPorCpf(cpfCliente); // Método de busca por CPF

        if (c1 != null) {
            if (clienteDao.deletar(c1)) {
                System.out.println("Sucesso: Cliente removido.");
            } else {
                System.out.println("Erro ao remover cliente.");
            }
        } else {
            System.out.println("Cliente não encontrado.");
        }
    }

    // Menu de Cliente
    public static void menuCliente(Scanner scanner) throws IOException, ClassNotFoundException {
        ClienteDAO clienteDao = new ClienteDAO();
        boolean sairCliente = false;

        while (!sairCliente) {
            System.out.println("\n=== MENU CLIENTE ===");
            System.out.println("1 - Adicionar um Cliente");
            System.out.println("2 - Remover um Cliente");
            System.out.println("3 - Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            int opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    adicionarCliente(scanner, clienteDao);
                    break;
                case 2:
                    removerCliente(scanner, clienteDao);
                    break;
                case 3:
                    sairCliente = true;
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        }
    }
}
