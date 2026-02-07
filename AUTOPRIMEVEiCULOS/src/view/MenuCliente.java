package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import controller.ClienteController;
import model.Cliente;

public class MenuCliente extends JFrame {

    // 1. Agora o controller pertence ao Objeto, não é mais static
    private ClienteController controller;

    // 2. CONSTRUTOR (Aqui é onde a mágica acontece quando dão 'new MenuCliente()')
    public MenuCliente() {
        super("Gestão de Clientes - AUTO PRIME LTDA");

        // Inicializa o Controller
        try {
            controller = new ClienteController();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro crítico: " + e.getMessage());
            // Fecha só essa janela se der erro, não o app todo
            dispose();
            return;
        }

        // Configurações da Janela
        // IMPORTANTE: DISPOSE fecha só essa janela e volta pro Menu Principal
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH); // Abre maximizada
        setLocationRelativeTo(null); // Centraliza na tela

        // Usar GridBagLayout para centralização perfeita
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        // Painel principal
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBorder(new EmptyBorder(20, 40, 20, 40));

        // Título da seção
        JLabel titulo = new JLabel("GESTÃO DE CLIENTES", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 70, 140));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Sub-título
        JLabel subtitulo = new JLabel("AUTO PRIME LTDA", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(102, 102, 102));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Espaçamento
        panelCentral.add(titulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 10)));
        panelCentral.add(subtitulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));

        // Botões estilizados (azuis padrão)
        JButton btnAdicionarCliente = criarBotaoAzul("Adicionar Cliente");
        JButton btnRemoverCliente = criarBotaoAzul("Remover Cliente");
        JButton btnBuscarCliente = criarBotaoAzul("Buscar Cliente");
        JButton btnAtualizarCliente = criarBotaoAzul("Atualizar Cliente");
        JButton btnSair = criarBotaoVermelho("Fechar Janela");

        // Adicionar botões ao painel com espaçamento
        panelCentral.add(btnAdicionarCliente);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnRemoverCliente);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnBuscarCliente);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnAtualizarCliente);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnSair);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));

        // Mensagem informativa
        JLabel infoLabel = new JLabel("<html><center>Sistema de Gerenciamento de Clientes<br>Selecione uma operação</center></html>", SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        infoLabel.setForeground(new Color(134, 142, 150));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(infoLabel);

        // Configurar GridBagConstraints para centralização
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.CENTER;
        gbc.anchor = GridBagConstraints.CENTER;

        // Adicionar painel ao frame
        add(panelCentral, gbc);

        // --- AÇÕES (MANTIDAS INTACTAS) ---
        btnAdicionarCliente.addActionListener(e -> adicionarCliente());
        btnRemoverCliente.addActionListener(e -> removerCliente());
        btnBuscarCliente.addActionListener(e -> buscarCliente());
        btnAtualizarCliente.addActionListener(e -> atualizarCliente());
        btnSair.addActionListener(e -> dispose());
    }

    // Método auxiliar para criar botões azuis (padrão)
    private JButton criarBotaoAzul(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(new Color(0, 100, 200)); // Azul corporativo
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorderPainted(true);
        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0, 80, 180), 1),
                BorderFactory.createEmptyBorder(10, 30, 10, 30)
        ));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(250, 45));

        // Efeito hover
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(new Color(0, 120, 220));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(new Color(0, 100, 200));
            }
        });

        return botao;
    }

    // Método auxiliar para criar botão vermelho (sair)
    private JButton criarBotaoVermelho(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(new Color(200, 50, 50)); // Vermelho
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setBorderPainted(true);
        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(180, 40, 40), 1),
                BorderFactory.createEmptyBorder(10, 30, 10, 30)
        ));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(250, 45));

        // Efeito hover
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(new Color(220, 60, 60));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(new Color(200, 50, 50));
            }
        });

        return botao;
    }

    // --- MÉTODOS DE AÇÃO ---

    // MÉTODO ADICIONAR CLIENTE COM CAMPOS MENORES E BOTÃO CANCELAR
    private void adicionarCliente() {
        JFrame addFrame = new JFrame("Adicionar Cliente");
        addFrame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Abre maximizada
        addFrame.setLayout(new BorderLayout());
        addFrame.setLocationRelativeTo(null);

        // Painel principal centralizado
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10); // Margens pequenas

        // Painel interno para os campos
        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10),
                "Informações do Cliente",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                new Color(0, 70, 140)
        ));

        // Campos ORIGINAIS do seu código (mantidos)
        JTextField cpfField = new JTextField();
        JTextField nomeField = new JTextField();
        JTextField telefoneField = new JTextField();
        JTextField emailField = new JTextField();

        // Configurar campos para serem MENORES
        Dimension tamanhoCampo = new Dimension(180, 25); // Tamanho reduzido
        cpfField.setPreferredSize(tamanhoCampo);
        nomeField.setPreferredSize(tamanhoCampo);
        telefoneField.setPreferredSize(tamanhoCampo);
        emailField.setPreferredSize(tamanhoCampo);

        // Fontes menores
        Font fonteCampo = new Font("Arial", Font.PLAIN, 12);
        cpfField.setFont(fonteCampo);
        nomeField.setFont(fonteCampo);
        telefoneField.setFont(fonteCampo);
        emailField.setFont(fonteCampo);

        // Labels menores
        Font fonteLabel = new Font("Arial", Font.PLAIN, 12);

        // Adicionar ao painel (mantendo a mesma ordem)
        panelCampos.add(new JLabel("CPF:") {{
            setFont(fonteLabel);
            setHorizontalAlignment(SwingConstants.RIGHT);
        }});
        panelCampos.add(cpfField);

        panelCampos.add(new JLabel("Nome:") {{
            setFont(fonteLabel);
            setHorizontalAlignment(SwingConstants.RIGHT);
        }});
        panelCampos.add(nomeField);

        panelCampos.add(new JLabel("Telefone:") {{
            setFont(fonteLabel);
            setHorizontalAlignment(SwingConstants.RIGHT);
        }});
        panelCampos.add(telefoneField);

        panelCampos.add(new JLabel("Email:") {{
            setFont(fonteLabel);
            setHorizontalAlignment(SwingConstants.RIGHT);
        }});
        panelCampos.add(emailField);

        // Painel de botões - AGORA COM DOIS BOTÕES
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));

        JButton saveButton = new JButton("Salvar");
        saveButton.setPreferredSize(new Dimension(90, 30)); // Botão menor
        saveButton.setFont(new Font("Arial", Font.PLAIN, 12)); // Fonte menor

        // Botão Cancelar
        JButton cancelButton = new JButton("Cancelar");
        cancelButton.setPreferredSize(new Dimension(90, 30)); // Botão menor
        cancelButton.setFont(new Font("Arial", Font.PLAIN, 12)); // Fonte menor

        // Botão Salvar em azul
        saveButton.setBackground(new Color(0, 100, 200));
        saveButton.setForeground(Color.WHITE);
        saveButton.setFocusPainted(false);

        // Botão Cancelar em cinza
        cancelButton.setBackground(new Color(108, 117, 125));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setFocusPainted(false);

        panelBotoes.add(saveButton);
        panelBotoes.add(cancelButton);

        // Adicionar ao painel principal
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        panelPrincipal.add(panelCampos, gbc);

        gbc.gridy = 1;
        panelPrincipal.add(panelBotoes, gbc);

        addFrame.add(panelPrincipal, BorderLayout.CENTER);

        // --- AQUI A LÓGICA DO SALVAR PERMANECE 100% INTACTA ---
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    controller.cadastrar(
                            cpfField.getText(),
                            nomeField.getText(),
                            telefoneField.getText(),
                            emailField.getText());
                    JOptionPane.showMessageDialog(addFrame, "Cliente salvo!");
                    addFrame.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(addFrame, "Erro: " + ex.getMessage());
                }
            }
        });

        // --- AÇÃO DO BOTÃO CANCELAR (FECHA A JANELA SEM SALVAR) ---
        cancelButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addFrame.dispose(); // Apenas fecha a janela
            }
        });

        // Permite fechar com o X da janela também
        addFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        addFrame.setVisible(true);
    }

    // MÉTODO ATUALIZAR CLIENTE COM MESMA LÓGICA DO ADICIONAR CLIENTE
    private void atualizarCliente() {
        String cpf = JOptionPane.showInputDialog("Digite o CPF para editar:");
        if (cpf == null || cpf.trim().isEmpty()) return;

        try {
            Cliente cliente = controller.buscarPorCpf(cpf);
            if (cliente == null) {
                JOptionPane.showMessageDialog(null, "Cliente não encontrado!");
                return;
            }

            JFrame editFrame = new JFrame("Editar Cliente");
            editFrame.setExtendedState(JFrame.MAXIMIZED_BOTH); // Abre maximizada
            editFrame.setLayout(new BorderLayout());
            editFrame.setLocationRelativeTo(null);

            // Painel principal centralizado
            JPanel panelPrincipal = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 10, 5, 10); // Margens pequenas

            // Painel interno para os campos
            JPanel panelCampos = new JPanel(new GridLayout(4, 2, 10, 10));
            panelCampos.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(10, 10, 10, 10),
                    "Editar Informações do Cliente",
                    TitledBorder.CENTER,
                    TitledBorder.TOP,
                    new Font("Arial", Font.BOLD, 14),
                    new Color(0, 70, 140)
            ));

            // Campos para edição
            JTextField cpfField = new JTextField(cliente.getCpf());
            cpfField.setEditable(false);
            cpfField.setBackground(Color.LIGHT_GRAY);

            JTextField nomeField = new JTextField(cliente.getNome());
            JTextField telefoneField = new JTextField(cliente.getTelefone());
            JTextField emailField = new JTextField(cliente.getEmail());

            // Configurar campos para serem MENORES (mesmo tamanho do adicionarCliente)
            Dimension tamanhoCampo = new Dimension(180, 25); // Tamanho reduzido
            cpfField.setPreferredSize(tamanhoCampo);
            nomeField.setPreferredSize(tamanhoCampo);
            telefoneField.setPreferredSize(tamanhoCampo);
            emailField.setPreferredSize(tamanhoCampo);

            // Fontes menores
            Font fonteCampo = new Font("Arial", Font.PLAIN, 12);
            cpfField.setFont(fonteCampo);
            nomeField.setFont(fonteCampo);
            telefoneField.setFont(fonteCampo);
            emailField.setFont(fonteCampo);

            // Labels menores
            Font fonteLabel = new Font("Arial", Font.PLAIN, 12);

            // Adicionar ao painel
            panelCampos.add(new JLabel("CPF (somente leitura):") {{
                setFont(fonteLabel);
                setHorizontalAlignment(SwingConstants.RIGHT);
            }});
            panelCampos.add(cpfField);

            panelCampos.add(new JLabel("Nome:") {{
                setFont(fonteLabel);
                setHorizontalAlignment(SwingConstants.RIGHT);
            }});
            panelCampos.add(nomeField);

            panelCampos.add(new JLabel("Telefone:") {{
                setFont(fonteLabel);
                setHorizontalAlignment(SwingConstants.RIGHT);
            }});
            panelCampos.add(telefoneField);

            panelCampos.add(new JLabel("Email:") {{
                setFont(fonteLabel);
                setHorizontalAlignment(SwingConstants.RIGHT);
            }});
            panelCampos.add(emailField);

            // Painel de botões - MESMA LÓGICA DO ADICIONAR CLIENTE
            JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));

            JButton updateButton = new JButton("Atualizar");
            updateButton.setPreferredSize(new Dimension(90, 30)); // Botão menor
            updateButton.setFont(new Font("Arial", Font.PLAIN, 12)); // Fonte menor

            // Botão Cancelar
            JButton cancelButton = new JButton("Cancelar");
            cancelButton.setPreferredSize(new Dimension(90, 30)); // Botão menor
            cancelButton.setFont(new Font("Arial", Font.PLAIN, 12)); // Fonte menor

            // Botão Atualizar em azul
            updateButton.setBackground(new Color(0, 100, 200));
            updateButton.setForeground(Color.WHITE);
            updateButton.setFocusPainted(false);

            // Botão Cancelar em cinza
            cancelButton.setBackground(new Color(108, 117, 125));
            cancelButton.setForeground(Color.WHITE);
            cancelButton.setFocusPainted(false);

            panelBotoes.add(updateButton);
            panelBotoes.add(cancelButton);

            // Adicionar ao painel principal
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            panelPrincipal.add(panelCampos, gbc);

            gbc.gridy = 1;
            panelPrincipal.add(panelBotoes, gbc);

            editFrame.add(panelPrincipal, BorderLayout.CENTER);

            // --- AÇÃO DO BOTÃO ATUALIZAR (MANTIDA INTACTA) ---
            updateButton.addActionListener(e -> {
                try {
                    cliente.setNome(nomeField.getText());
                    cliente.setTelefone(telefoneField.getText());
                    cliente.setEmail(emailField.getText());

                    controller.atualizar(cliente);
                    JOptionPane.showMessageDialog(editFrame, "Atualizado!");
                    editFrame.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(editFrame, "Erro: " + ex.getMessage());
                }
            });

            // --- AÇÃO DO BOTÃO CANCELAR (MESMA LÓGICA DO ADICIONAR CLIENTE) ---
            cancelButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    editFrame.dispose(); // Apenas fecha a janela
                }
            });

            // Permite fechar com o X da janela também
            editFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            editFrame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

    // MÉTODO REMOVER CLIENTE (MANTIDO ORIGINAL)
    private void removerCliente() {
        String cpf = JOptionPane.showInputDialog("Digite o CPF para remover:");
        if (cpf == null || cpf.trim().isEmpty()) return;
        try {
            controller.deletar(cpf);
            JOptionPane.showMessageDialog(null, "Removido!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

    // MÉTODO BUSCAR CLIENTE (MANTIDO ORIGINAL)
    private void buscarCliente() {
        String cpf = JOptionPane.showInputDialog("Digite o CPF:");
        if (cpf == null || cpf.trim().isEmpty()) return;
        try {
            Cliente cliente = controller.buscarPorCpf(cpf);
            if (cliente != null) {
                JOptionPane.showMessageDialog(null, "Encontrado:\n" +
                        "Nome: " + cliente.getNome() + "\n" +
                        "Email: " + cliente.getEmail() + "\n" +
                        "Telefone: " + cliente.getTelefone());
            } else {
                JOptionPane.showMessageDialog(null, "⚠ Não encontrado.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }
}