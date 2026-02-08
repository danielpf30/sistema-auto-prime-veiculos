package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class InterfaceGrafica extends JFrame {

    public static void main(String[] args) {
        // Criar a janela do Menu Principal
        JFrame frame = new JFrame("AUTO PRIME LTDA - Sistema Integrado");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setLocationRelativeTo(null);

        // Gradiente de fundo
        frame.setContentPane(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(240, 245, 250);
                Color color2 = new Color(255, 255, 255);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        });

        frame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Painel central com sombra e arredondamento
        JPanel panelCentral = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(255, 255, 255, 230));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

                g2.setColor(new Color(0, 0, 0, 20));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 20, 20);
                g2.dispose();
            }
        };

        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBorder(new EmptyBorder(40, 50, 40, 50));
        panelCentral.setOpaque(false);

        // Logo/Ícone
        JLabel iconLabel = new JLabel("🏢", SwingConstants.CENTER);
        iconLabel.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 60));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(iconLabel);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 10)));

        // Título principal
        JLabel titulo = new JLabel("AUTO PRIME LTDA") {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 70, 140), getWidth(), 0, new Color(0, 120, 215));
                g2.setPaint(gp);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = ((getHeight() - fm.getHeight()) / 2) + fm.getAscent();
                g2.drawString(getText(), x, y);
            }
        };
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 32));
        titulo.setPreferredSize(new Dimension(400, 50));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Subtítulo
        JLabel subtitulo = new JLabel("Sistema de Gerenciamento Automotivo");
        subtitulo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        subtitulo.setForeground(new Color(80, 80, 80));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelCentral.add(titulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 5)));
        panelCentral.add(subtitulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));

        // Painel de botões
        JPanel panelBotoes = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(new Color(249, 250, 251));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                g2.setColor(new Color(229, 231, 235));
                g2.drawRoundRect(0, 0, getWidth()-1, getHeight()-1, 15, 15);
            }
        };
        panelBotoes.setLayout(new BoxLayout(panelBotoes, BoxLayout.Y_AXIS));
        panelBotoes.setBorder(new EmptyBorder(30, 40, 30, 40));
        panelBotoes.setOpaque(false);
        panelBotoes.setMaximumSize(new Dimension(350, 450));

        // Título da seção de botões
        JLabel tituloBotoes = new JLabel("Módulos do Sistema");
        tituloBotoes.setFont(new Font("Segoe UI", Font.BOLD, 18));
        tituloBotoes.setForeground(new Color(0, 70, 140));
        tituloBotoes.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelBotoes.add(tituloBotoes);
        panelBotoes.add(Box.createRigidArea(new Dimension(0, 20)));

        // Botões estilizados
        JButton btnClientes = criarBotaoModerno("👥 Gerenciar Clientes", new Color(59, 130, 246));
        JButton btnFuncionarios = criarBotaoModerno("👨‍💼 Gerenciar Funcionários", new Color(139, 92, 246));
        JButton btnVeiculos = criarBotaoModerno("🚗 Gerenciar Veículos", new Color(16, 185, 129));
        JButton btnVendas = criarBotaoModerno("💰 Vendas", new Color(245, 158, 11));
        JButton btnSair = criarBotaoModerno("🚪 Sair do Sistema", new Color(239, 68, 68));

        // Espaçamento e adição dos botões
        panelBotoes.add(btnClientes);
        panelBotoes.add(Box.createRigidArea(new Dimension(0, 15)));
        panelBotoes.add(btnFuncionarios);
        panelBotoes.add(Box.createRigidArea(new Dimension(0, 15)));
        panelBotoes.add(btnVeiculos);
        panelBotoes.add(Box.createRigidArea(new Dimension(0, 15)));
        panelBotoes.add(btnVendas);
        panelBotoes.add(Box.createRigidArea(new Dimension(0, 15)));
        panelBotoes.add(btnSair);

        panelCentral.add(panelBotoes);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));

        // --- SISTEMA ONLINE ADICIONADO AQUI ---
        JPanel statusPanel = new JPanel();
        statusPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 0));
        statusPanel.setOpaque(false);

        // Indicador de status do sistema
        JLabel statusDot = new JLabel("●");
        statusDot.setFont(new Font("Segoe UI", Font.BOLD, 16));
        statusDot.setForeground(new Color(34, 197, 94)); // Verde (sistema ativo)

        JLabel statusText = new JLabel("Sistema Online");
        statusText.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusText.setForeground(new Color(107, 114, 128));

        statusPanel.add(statusDot);
        statusPanel.add(statusText);
        panelCentral.add(statusPanel);
        // --- FIM SISTEMA ONLINE ---

        // --- AQUI ACONTECE A NAVEGAÇÃO (View chama View) ---
        // Lógica mantida intacta
        btnClientes.addActionListener(e -> {
            MenuCliente tela = new MenuCliente();
            tela.setVisible(true);
        });

        btnFuncionarios.addActionListener(e -> {
            MenuFuncionario tela = new MenuFuncionario();
            tela.setVisible(true);
        });

        btnVeiculos.addActionListener(e -> {
            MenuVeiculo tela = new MenuVeiculo();
            tela.setVisible(true);
        });

        btnVendas.addActionListener(e -> {
            MenuVenda tela = new MenuVenda();
            tela.setVisible(true);
        });

        btnSair.addActionListener(e -> System.exit(0));

        // Configurar GridBagConstraints para centralização
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.CENTER;
        gbc.anchor = GridBagConstraints.CENTER;

        // Adicionar o painel central ao frame
        frame.add(panelCentral, gbc);

        // Rodapé elegante
        JPanel footerPanel = new JPanel();
        footerPanel.setLayout(new BoxLayout(footerPanel, BoxLayout.Y_AXIS));
        footerPanel.setOpaque(false);
        footerPanel.setBorder(new EmptyBorder(10, 0, 10, 0));

        JLabel rodape1 = new JLabel("© 2026 Auto Prime LTDA - Todos os direitos reservados");
        rodape1.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        rodape1.setForeground(new Color(156, 163, 175));
        rodape1.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel rodape2 = new JLabel("Sistema versão 2.1.0 | Desenvolvido com Java Swing");
        rodape2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
        rodape2.setForeground(new Color(209, 213, 219));
        rodape2.setAlignmentX(Component.CENTER_ALIGNMENT);

        footerPanel.add(rodape1);
        footerPanel.add(Box.createRigidArea(new Dimension(0, 3)));
        footerPanel.add(rodape2);

        gbc.gridy = 1;
        gbc.weighty = 0.0;
        gbc.anchor = GridBagConstraints.SOUTH;
        frame.add(footerPanel, gbc);

        frame.setVisible(true);
    }

    // Método auxiliar para criar botões modernos
    private static JButton criarBotaoModerno(String texto, Color corBase) {
        JButton botao = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                if (getModel().isPressed()) {
                    g2.setColor(corBase.darker().darker());
                } else if (getModel().isRollover()) {
                    g2.setColor(corBase.brighter());
                } else {
                    g2.setColor(corBase);
                }

                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);

                // Sombra interna
                g2.setColor(new Color(255, 255, 255, 30));
                g2.fillRoundRect(2, 2, getWidth()-4, getHeight()/2, 8, 8);

                g2.dispose();
                super.paintComponent(g);
            }
        };

        botao.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setContentAreaFilled(false);
        botao.setBorder(BorderFactory.createEmptyBorder(12, 25, 12, 25));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(280, 50));

        // Efeitos de hover
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.repaint();
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.repaint();
            }
        });

        return botao;
    }
}