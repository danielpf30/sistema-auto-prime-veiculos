package view;

import javax.swing.*;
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
        super("Gestão de Clientes");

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
        setSize(700, 500);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null); // Centraliza na tela

        // Painel de Botões
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(5, 1, 10, 10)); // Com espaçamento
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Bordas

        JButton btnAdicionarCliente = new JButton("Adicionar Cliente");
        JButton btnRemoverCliente = new JButton("Remover Cliente");
        JButton btnBuscarCliente = new JButton("Buscar Cliente");
        JButton btnAtualizarCliente = new JButton("Atualizar Cliente");
        JButton btnSair = new JButton("Fechar Janela");

        menuPanel.add(btnAdicionarCliente);
        menuPanel.add(btnRemoverCliente);
        menuPanel.add(btnBuscarCliente);
        menuPanel.add(btnAtualizarCliente);
        menuPanel.add(btnSair);

        add(menuPanel, BorderLayout.CENTER);

        // --- AÇÕES (Agora chamam métodos sem 'static') ---

        btnAdicionarCliente.addActionListener(e -> adicionarCliente());
        btnRemoverCliente.addActionListener(e -> removerCliente());
        btnBuscarCliente.addActionListener(e -> buscarCliente());
        btnAtualizarCliente.addActionListener(e -> atualizarCliente());

        // Botão Sair fecha só esta janela
        btnSair.addActionListener(e -> dispose());
    }

    // --- MÉTODOS DE AÇÃO (Removemos o 'static') ---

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