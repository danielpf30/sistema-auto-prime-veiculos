package view;

import controller.FuncionarioController;
import model.Funcionario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.Set;

public class MenuFuncionario extends JFrame {

    private FuncionarioController controller;

    public MenuFuncionario() {
        super("Gestão de Funcionários - AUTO PRIME LTDA");

        try {
            controller = new FuncionarioController();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro crítico: " + e.getMessage());
            dispose();
            return;
        }

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        // Layout Principal
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBorder(new EmptyBorder(20, 40, 20, 40));

        // Títulos
        JLabel titulo = new JLabel("GESTÃO DE FUNCIONÁRIOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 70, 140));
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("AUTO PRIME LTDA", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(102, 102, 102));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelCentral.add(titulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 10)));
        panelCentral.add(subtitulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));

        // Botões
        JButton btnAdicionar = criarBotaoAzul("Adicionar Funcionário");
        JButton btnListar = criarBotaoAzul("Listar Todos");
        JButton btnBuscar = criarBotaoAzul("Buscar por CPF");
        JButton btnAtualizar = criarBotaoAzul("Atualizar Dados");
        JButton btnRemover = criarBotaoAzul("Remover Funcionário");
        JButton btnSair = criarBotaoVermelho("Fechar Janela");

        panelCentral.add(btnAdicionar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnListar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnBuscar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnAtualizar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnRemover);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));
        panelCentral.add(btnSair);

        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.CENTER;
        gbc.anchor = GridBagConstraints.CENTER;
        add(panelCentral, gbc);

        // Ações
        btnAdicionar.addActionListener(e -> adicionarFuncionario());
        btnListar.addActionListener(e -> listarFuncionarios());
        btnBuscar.addActionListener(e -> buscarFuncionario());
        btnAtualizar.addActionListener(e -> atualizarFuncionario());
        btnRemover.addActionListener(e -> removerFuncionario());
        btnSair.addActionListener(e -> dispose());
    }

    // --- Métodos Visuais ---
    private JButton criarBotaoAzul(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(new Color(0, 100, 200));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setMaximumSize(new Dimension(250, 45));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        return botao;
    }

    private JButton criarBotaoVermelho(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(new Color(200, 50, 50));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setMaximumSize(new Dimension(250, 45));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        return botao;
    }

    // --- AÇÕES ---

    private void adicionarFuncionario() {
        JFrame addFrame = new JFrame("Novo Funcionário");
        addFrame.setSize(500, 500);
        addFrame.setLayout(new BorderLayout());
        addFrame.setLocationRelativeTo(null);

        JPanel panelCampos = new JPanel(new GridLayout(6, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtCpf = new JTextField();
        JTextField txtNome = new JTextField();

        // AQUI ESTÁ A MÁGICA: JComboBox pegando do Controller
        JComboBox<String> comboCargo = new JComboBox<>(controller.getListaCargos());

        JTextField txtTelefone = new JTextField();
        JTextField txtEmail = new JTextField();
        JPasswordField txtSenha = new JPasswordField(); // Senha escondida

        panelCampos.add(new JLabel("CPF:")); panelCampos.add(txtCpf);
        panelCampos.add(new JLabel("Nome:")); panelCampos.add(txtNome);
        panelCampos.add(new JLabel("Cargo:")); panelCampos.add(comboCargo);
        panelCampos.add(new JLabel("Telefone:")); panelCampos.add(txtTelefone);
        panelCampos.add(new JLabel("Email:")); panelCampos.add(txtEmail);
        panelCampos.add(new JLabel("Senha:")); panelCampos.add(txtSenha);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setBackground(new Color(0, 100, 200));
        btnSalvar.setForeground(Color.WHITE);

        addFrame.add(panelCampos, BorderLayout.CENTER);
        addFrame.add(btnSalvar, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> {
            try {
                String cargoSelecionado = (String) comboCargo.getSelectedItem();
                controller.cadastrar(
                        txtCpf.getText(),
                        txtNome.getText(),
                        cargoSelecionado,
                        txtTelefone.getText(),
                        txtEmail.getText(),
                        new String(txtSenha.getPassword())
                );
                JOptionPane.showMessageDialog(addFrame, "Funcionário salvo com sucesso!");
                addFrame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(addFrame, "Erro: " + ex.getMessage());
            }
        });

        addFrame.setVisible(true);
    }

    private void listarFuncionarios() {
        try {
            Set<Funcionario> lista = controller.listarTodos();
            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 14));

            if (lista.isEmpty()) {
                area.setText("\n  Nenhum funcionário cadastrado.");
            } else {
                for (Funcionario f : lista) {
                    area.append(" NOME: " + f.getNome() + " | CPF: " + f.getCpf() + "\n");
                    area.append(" CARGO: " + f.getCargo() + " | SALÁRIO: R$ " + f.getSalario() + "\n");
                    area.append(" --------------------------------------------------\n");
                }
            }

            JFrame listFrame = new JFrame("Lista de Funcionários");
            listFrame.setSize(600, 500);
            listFrame.add(new JScrollPane(area));
            listFrame.setLocationRelativeTo(null);
            listFrame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

    private void buscarFuncionario() {
        String cpf = JOptionPane.showInputDialog("Digite o CPF:");
        if(cpf != null && !cpf.isEmpty()) {
            try {
                Funcionario f = controller.buscarPorCpf(cpf);
                if(f != null) {
                    String msg = "Nome: " + f.getNome() + "\nCargo: " + f.getCargo() +
                            "\nSalário: R$ " + f.getSalario();
                    JOptionPane.showMessageDialog(null, msg);
                } else {
                    JOptionPane.showMessageDialog(null, "Não encontrado.");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
            }
        }
    }

    private void atualizarFuncionario() {
        String cpf = JOptionPane.showInputDialog("Digite o CPF para editar:");
        if (cpf == null || cpf.trim().isEmpty()) return;

        try {
            Funcionario f = controller.buscarPorCpf(cpf);
            if (f == null) {
                JOptionPane.showMessageDialog(null, "Funcionário não encontrado!");
                return;
            }

            JFrame editFrame = new JFrame("Editar: " + f.getNome());
            editFrame.setSize(500, 500);
            editFrame.setLayout(new BorderLayout());
            editFrame.setLocationRelativeTo(null);

            JPanel panelCampos = new JPanel(new GridLayout(6, 2, 10, 10));
            panelCampos.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            JTextField txtNome = new JTextField(f.getNome());

            // ComboBox já selecionando o cargo atual dele
            JComboBox<String> comboCargo = new JComboBox<>(controller.getListaCargos());
            comboCargo.setSelectedItem(f.getCargo());

            JTextField txtTelefone = new JTextField(f.getTelefone());
            JTextField txtEmail = new JTextField(f.getEmail());
            JPasswordField txtSenha = new JPasswordField(f.getSenha());

            panelCampos.add(new JLabel("CPF (Fixo):"));
            JTextField txtCpfFixo = new JTextField(f.getCpf());
            txtCpfFixo.setEditable(false);
            panelCampos.add(txtCpfFixo);

            panelCampos.add(new JLabel("Nome:")); panelCampos.add(txtNome);
            panelCampos.add(new JLabel("Cargo:")); panelCampos.add(comboCargo);
            panelCampos.add(new JLabel("Telefone:")); panelCampos.add(txtTelefone);
            panelCampos.add(new JLabel("Email:")); panelCampos.add(txtEmail);
            panelCampos.add(new JLabel("Senha:")); panelCampos.add(txtSenha);

            JButton btnAtualizar = new JButton("Atualizar");
            btnAtualizar.setBackground(new Color(0, 100, 200));
            btnAtualizar.setForeground(Color.WHITE);

            editFrame.add(panelCampos, BorderLayout.CENTER);
            editFrame.add(btnAtualizar, BorderLayout.SOUTH);

            btnAtualizar.addActionListener(e -> {
                try {
                    f.setNome(txtNome.getText());
                    f.setCargo((String) comboCargo.getSelectedItem()); // Vai recalcular salário!
                    f.setTelefone(txtTelefone.getText());
                    f.setEmail(txtEmail.getText());
                    f.setSenha(new String(txtSenha.getPassword()));

                    controller.atualizar(f);
                    JOptionPane.showMessageDialog(editFrame, "Atualizado! Salário recalculado.");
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

    private void removerFuncionario() {
        String cpf = JOptionPane.showInputDialog("Digite o CPF para remover:");
        if (cpf != null && !cpf.isEmpty()) {
            try {
                controller.deletar(cpf);
                JOptionPane.showMessageDialog(null, "Removido com sucesso!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
            }
        }
    }
}