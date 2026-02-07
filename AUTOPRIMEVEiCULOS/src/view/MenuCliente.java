package view;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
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
        setSize(450, 500); // Tamanho ajustado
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
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(new Color(0, 70, 140));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Sub-título
        JLabel subtitulo = new JLabel("AUTO PRIME LTDA", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 12));
        subtitulo.setForeground(new Color(102, 102, 102));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Espaçamento
        panelCentral.add(titulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 5)));
        panelCentral.add(subtitulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 25)));

        // Botões estilizados (todos com mesma cor neutra)
        JButton btnAdicionarCliente = criarBotaoEstilizado("Adicionar Cliente");
        JButton btnRemoverCliente = criarBotaoEstilizado("Remover Cliente");
        JButton btnBuscarCliente = criarBotaoEstilizado("Buscar Cliente");
        JButton btnAtualizarCliente = criarBotaoEstilizado("Atualizar Cliente");
        JButton btnSair = criarBotaoEstilizado("Fechar Janela");

        // Adicionar botões ao painel com espaçamento
        panelCentral.add(btnAdicionarCliente);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 12)));
        panelCentral.add(btnRemoverCliente);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 12)));
        panelCentral.add(btnBuscarCliente);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 12)));
        panelCentral.add(btnAtualizarCliente);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 12)));
        panelCentral.add(btnSair);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));

        // Mensagem informativa
        JLabel infoLabel = new JLabel("<html><center>Sistema de Gerenciamento de Clientes<br>Selecione uma operação</center></html>", SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 11));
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

    // Método auxiliar para criar botões estilizados (cor neutra)
    private JButton criarBotaoEstilizado(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 13));
        botao.setBackground(new Color(240, 240, 240)); // Cinza claro neutro
        botao.setForeground(Color.BLACK); // Texto preto
        botao.setFocusPainted(false);
        botao.setBorderPainted(true);
        botao.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                BorderFactory.createEmptyBorder(8, 25, 8, 25)
        ));
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(220, 40));

        // Efeito hover sutil
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                botao.setBackground(new Color(230, 230, 230)); // Cinza um pouco mais escuro
                botao.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(100, 149, 237), 1), // Azul suave
                        BorderFactory.createEmptyBorder(8, 25, 8, 25)
                ));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                botao.setBackground(new Color(240, 240, 240)); // Volta ao cinza claro
                botao.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
                        BorderFactory.createEmptyBorder(8, 25, 8, 25)
                ));
            }
        });

        return botao;
    }

    // --- MÉTODOS DE AÇÃO (MANTIDOS INTACTOS - sem alterações) ---

    private void adicionarCliente() {
        JFrame addFrame = new JFrame("Adicionar Cliente");
        addFrame.setSize(400, 300);
        addFrame.setLayout(new GridLayout(5, 2));
        addFrame.setLocationRelativeTo(null);

        JTextField cpfField = new JTextField();
        JTextField nomeField = new JTextField();
        JTextField telefoneField = new JTextField();
        JTextField emailField = new JTextField();
        JButton saveButton = new JButton("Salvar");

        addFrame.add(new JLabel(" CPF:")); addFrame.add(cpfField);
        addFrame.add(new JLabel(" Nome:")); addFrame.add(nomeField);
        addFrame.add(new JLabel(" Telefone:")); addFrame.add(telefoneField);
        addFrame.add(new JLabel(" Email:")); addFrame.add(emailField);
        addFrame.add(new JLabel("")); addFrame.add(saveButton);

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
        addFrame.setVisible(true);
    }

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
            editFrame.setSize(400, 300);
            editFrame.setLayout(new GridLayout(5, 2));
            editFrame.setLocationRelativeTo(null);

            JTextField cpfField = new JTextField(cliente.getCpf());
            cpfField.setEditable(false);
            cpfField.setBackground(Color.LIGHT_GRAY);

            JTextField nomeField = new JTextField(cliente.getNome());
            JTextField telefoneField = new JTextField(cliente.getTelefone());
            JTextField emailField = new JTextField(cliente.getEmail());
            JButton updateButton = new JButton("Atualizar");

            editFrame.add(new JLabel(" CPF (Fixo):")); editFrame.add(cpfField);
            editFrame.add(new JLabel(" Nome:")); editFrame.add(nomeField);
            editFrame.add(new JLabel(" Telefone:")); editFrame.add(telefoneField);
            editFrame.add(new JLabel(" Email:")); editFrame.add(emailField);
            editFrame.add(new JLabel("")); editFrame.add(updateButton);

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
            editFrame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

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