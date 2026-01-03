package view;

import model.Cliente;
import service.ClienteService;


import java.util.Scanner;

public class MenuCliente {


    // Função de Adicionar Cliente
    public static void adicionarCliente(Scanner scanner, ClienteService service){
        System.out.print("Digite o CPF do cliente: ");
        String cpfCliente = scanner.nextLine();

        System.out.print("Digite o nome do cliente: ");
        String nomeCliente = scanner.nextLine();

        System.out.print("Digite o telefone do cliente: ");
        String telefoneCliente = scanner.nextLine();

        System.out.print("Digite o email do cliente: ");
        String emailCliente = scanner.nextLine();

        Cliente c1 = new Cliente(cpfCliente, nomeCliente, telefoneCliente, emailCliente);

        try {
            // Tenta salvar via Service
            service.salvar(c1);
            System.out.println(" Sucesso: Cliente salvo!");
        } catch (Exception e) {
            // Se o Service reclamar (CPF vazio, duplicado, etc), imprime o motivo exato aqui
            System.out.println(" Erro: " + e.getMessage());
        }
    }

    // Função de Remover Cliente
    public static void removerCliente(Scanner scanner,ClienteService service){
        System.out.print("Digite o CPF do cliente a ser removido: ");
        String cpfCliente = scanner.nextLine();

        try {
           service.deletar(cpfCliente);
            System.out.println(" Sucesso: Cliente removido.");
        } catch (Exception e) {
            System.out.println(" Erro ao remover: " + e.getMessage());
        }
    }

    // Função de Atualizar Cliente
    public static void atualizarCliente(Scanner scanner, ClienteService service) {
        System.out.println("\n--- Atualizar Cliente ---");
        System.out.print("Digite o CPF do cliente que deseja alterar: ");
        String cpf = scanner.nextLine();

        try {
            // Passo 1: Busca o cliente original
            Cliente clienteExistente = service.buscarPorCpf(cpf);
            if (clienteExistente == null) {
                System.out.println(" Cliente não encontrado.");
                return;
            }

            // Passo 2: Mostra os dados e pede novos (lógica de "Enter para manter")
            System.out.println("Dados atuais encontrado. Pressione ENTER para manter o valor atual.");

            System.out.println("Nome atual: " + clienteExistente.getNome());
            System.out.print("Novo Nome: ");
            String novoNome = scanner.nextLine();
            if (!novoNome.isEmpty()) clienteExistente.setNome(novoNome);

            System.out.println("Telefone atual: " + clienteExistente.getTelefone());
            System.out.print("Novo Telefone: ");
            String novoTelefone = scanner.nextLine();
            if (!novoTelefone.isEmpty()) clienteExistente.setTelefone(novoTelefone);

            System.out.println("Email atual: " + clienteExistente.getEmail());
            System.out.print("Novo Email: ");
            String novoEmail = scanner.nextLine();
            if (!novoEmail.isEmpty()) clienteExistente.setEmail(novoEmail);

            // Passo 3: Manda atualizar
            service.atualizar(clienteExistente);
            System.out.println(" Cliente atualizado com sucesso!");

        } catch (Exception e) {
            System.out.println(" Erro ao atualizar: " + e.getMessage());
        }
    }

    // Menu de Cliente
    public static void menuCliente(Scanner scanner){
        ClienteService service = new ClienteService();
        boolean sairCliente = false;

        while (!sairCliente) {
            System.out.println("\n=== MENU CLIENTE ===");
            System.out.println("1 - Adicionar um Cliente");
            System.out.println("2 - Remover um Cliente");
            System.out.println("3 - Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");

            try {
                int opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        adicionarCliente(scanner, service);
                        break;
                    case 2:
                        removerCliente(scanner, service);
                        break;
                    case 3:
                        sairCliente = true;
                        break;
                    default:
                        System.out.println("Opção inválida, tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número válido.");
            }
        }
    }
}
