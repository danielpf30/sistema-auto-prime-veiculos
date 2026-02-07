package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class InterfaceGrafica extends JFrame {

    public static void main(String[] args) {
        // Criar a janela do Menu Principal
        JFrame frame = new JFrame("Sistema Integrado - Home");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.setMinimumSize(new Dimension(350, 350));

        // Usar GridBagLayout para centralização perfeita
        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Painel central que conterá todos os elementos
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBorder(new EmptyBorder(20, 30, 20, 30));

        // Título AUTO PRIME LTDA
        JLabel titulo = new JLabel("AUTO PRIME LTDA", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setForeground(new Color(0, 70, 140)); // Azul escuro profissional
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Sub-título
        JLabel subtitulo = new JLabel("Sistema de Gerenciamento", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(102, 102, 102));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Espaçamento entre título e botões
        Component espacoTitulo = Box.createRigidArea(new Dimension(0, 30));

        // Botões menores e estilizados
        JButton btnClientes = criarBotaoEstilizado("Gerenciar Clientes");
        JButton btnVeiculos = criarBotaoEstilizado("Gerenciar Veículos");
        JButton btnVendas = criarBotaoEstilizado("Vendas");
        JButton btnSair = criarBotaoEstilizado("Sair");

        // Adicionar cor específica ao botão Sair
        btnSair.setBackground(new Color(200, 50, 50)); // Vermelho
        btnSair.setForeground(Color.WHITE);

        // --- AQUI ACONTECE A NAVEGAÇÃO (View chama View) ---
        // Lógica mantida intacta
        btnClientes.addActionListener(e -> {
            MenuCliente tela = new MenuCliente();
            tela.setVisible(true);
        });

        btnVeiculos.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Módulo Veículo em construção!");
        });

        btnSair.addActionListener(e -> System.exit(0));

        // Adicionar componentes ao painel central
        panelCentral.add(titulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 5)));
        panelCentral.add(subtitulo);
        panelCentral.add(espacoTitulo);
        panelCentral.add(btnClientes);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 12)));
        panelCentral.add(btnVeiculos);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 12)));
        panelCentral.add(btnVendas);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 12)));
        panelCentral.add(btnSair);

        // Configurar GridBagConstraints para centralização perfeita
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.CENTER;
        gbc.anchor = GridBagConstraints.CENTER;

        // Adicionar o painel central ao frame (centralizado)
        frame.add(panelCentral, gbc);

        // Rodapé
        JLabel rodape = new JLabel("© 2023 Auto Prime LTDA - Todos os direitos reservados", SwingConstants.CENTER);
        rodape.setFont(new Font("Arial", Font.PLAIN, 10));
        rodape.setForeground(new Color(150, 150, 150));
        rodape.setBorder(new EmptyBorder(5, 0, 5, 0));

        gbc.gridy = 1;
        gbc.weighty = 0.0;
        gbc.anchor = GridBagConstraints.SOUTH;
        frame.add(rodape, gbc);

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // Método auxiliar para criar botões estilizados
    private static JButton criarBotaoEstilizado(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 13));
        botao.setBackground(new Color(0, 100, 200)); // Azul corporativo
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorderPainted(true);
        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 80, 180), 1),
                BorderFactory.createEmptyBorder(6, 25, 6, 25)
        ));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(180, 38)); // Tamanho controlado

        // Efeito hover
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (!botao.getBackground().equals(new Color(200, 50, 50))) {
                    botao.setBackground(new Color(0, 120, 220));
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (!botao.getBackground().equals(new Color(200, 50, 50))) {
                    botao.setBackground(new Color(0, 100, 200));
                }
            }
        });

        return botao;
    }
}