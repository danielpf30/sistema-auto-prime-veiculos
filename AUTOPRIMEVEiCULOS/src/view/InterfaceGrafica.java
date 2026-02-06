package view;

import javax.swing.*;
import java.awt.*;

public class InterfaceGrafica extends JFrame {

    public static void main(String[] args) {
        // Criar a janela do Menu Principal
        JFrame frame = new JFrame("Sistema Integrado - Home");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Esse sim fecha o app
        frame.setSize(500, 400);
        frame.setLayout(new GridLayout(2, 2, 10, 10)); // Grade 2x2

        // Botões Gigantes
        JButton btnClientes = new JButton("Gerenciar Clientes ");
        JButton btnVeiculos = new JButton("Gerenciar Veículos ");
        JButton btnVendas = new JButton("Vendas ");
        JButton btnSair = new JButton("Sair ");

        // --- AQUI ACONTECE A NAVEGAÇÃO (View chama View) ---

        btnClientes.addActionListener(e -> {
            MenuCliente tela = new MenuCliente();
            tela.setVisible(true);
        });

        btnVeiculos.addActionListener(e -> {
            // Futuro: TelaVeiculo tela = new TelaVeiculo();
            // tela.setVisible(true);
            JOptionPane.showMessageDialog(null, "Módulo Veículo em construção!");
        });

        btnSair.addActionListener(e -> System.exit(0));

        // Adiciona botões e mostra
        frame.add(btnClientes);
        frame.add(btnVeiculos);
        frame.add(btnVendas);
        frame.add(btnSair);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}