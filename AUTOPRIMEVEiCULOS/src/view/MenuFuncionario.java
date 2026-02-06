package view;

import dao.FuncionarioDAO;
import model.Funcionario;

import java.io.IOException;
import java.util.Scanner;

public class MenuFuncionario {


    // Adicionar Funcionário
    public static void adicionarFuncionario(Scanner scanner, FuncionarioDAO funcDao) throws IOException, ClassNotFoundException {
        System.out.print("Digite o CPF do funcionário: ");
        String cpfFuncionario = scanner.nextLine();

        System.out.print("Digite o nome do funcionário: ");
        String nomeFuncionario = scanner.nextLine();

        System.out.print("Digite a matrícula do funcionário: ");
        String matriculaFuncionario = scanner.nextLine();

        System.out.print("Digite o cargo do funcionário: ");
        String cargoFuncionario = scanner.nextLine();

        System.out.print("Digite o email do funcionário: ");
        String emailFuncionario = scanner.nextLine();

        System.out.print("Digite o telefone do funcionário: ");
        String telefoneFuncionario = scanner.nextLine();

        System.out.print("Digite a senha do funcionário: ");
        String senhaFuncionario = scanner.nextLine();

        Funcionario f1 = new Funcionario(cpfFuncionario, nomeFuncionario, matriculaFuncionario, cargoFuncionario, emailFuncionario, telefoneFuncionario, senhaFuncionario);

        if (funcDao.salvar(f1)) {
            System.out.println("Sucesso: Funcionário salvo.");
        } else {
            System.out.println("Aviso: Funcionário já existia.");
        }
    }

    // Remover Funcionário
    public static void removerFuncionario(Scanner scanner, FuncionarioDAO funcDao) throws IOException, ClassNotFoundException {
        System.out.print("Digite o CPF do funcionário a ser removido: ");
        String cpfFuncionario = scanner.nextLine();

        Funcionario f1 = funcDao.buscarPorCpf(cpfFuncionario); // Método de busca por CPF

        if (f1 != null) {
            if (funcDao.deletar(f1)) {
                System.out.println("Sucesso: Funcionário removido.");
            } else {
                System.out.println("Erro ao remover funcionário.");
            }
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    // Menu de Funcionário
    public static void menuFuncionario(Scanner scanner) throws IOException, ClassNotFoundException {
        FuncionarioDAO funcDao = new FuncionarioDAO();
        boolean sairFuncionario = false;

        while (!sairFuncionario) {
            System.out.println("\n=== MENU FUNCIONÁRIO ===");
            System.out.println("1 - Adicionar um Funcionário");
            System.out.println("2 - Remover um Funcionário");
            System.out.println("3 - Voltar ao Menu Principal");
            System.out.print("Escolha uma opção: ");
            int opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:
                    adicionarFuncionario(scanner, funcDao);
                    break;
                case 2:
                    removerFuncionario(scanner, funcDao);
                    break;
                case 3:
                    sairFuncionario = true;
                    break;
                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        }
    }
}
