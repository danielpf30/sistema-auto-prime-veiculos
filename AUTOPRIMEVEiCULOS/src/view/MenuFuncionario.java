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

        // Mensagem informativa
        JLabel infoLabel = new JLabel("<html><center>Sistema de Gerenciamento de Funcionários<br>Selecione uma operação</center></html>", SwingConstants.CENTER);
        infoLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        infoLabel.setForeground(new Color(134, 142, 150));
        infoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));
        panelCentral.add(infoLabel);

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

    private JButton criarBotaoVermelho(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(new Color(200, 50, 50));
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

    // --- AÇÕES (FORMULÁRIOS NO ESTILO DO MenuCliente) ---

    private void adicionarFuncionario() {
        JFrame addFrame = new JFrame("Adicionar Funcionário");
        addFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        addFrame.setLayout(new BorderLayout());
        addFrame.setLocationRelativeTo(null);

        // Painel principal centralizado
        JPanel panelPrincipal = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);

        // Painel interno para os campos
        JPanel panelCampos = new JPanel(new GridLayout(6, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10),
                "Informações do Funcionário",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                new Color(0, 70, 140)
        ));

        // Campos
        JTextField txtCpf = new JTextField();
        JTextField txtNome = new JTextField();
        JComboBox<String> comboCargo = new JComboBox<>(controller.getListaCargos());
        JTextField txtTelefone = new JTextField();
        JTextField txtEmail = new JTextField();
        JPasswordField txtSenha = new JPasswordField();

        // Configurar campos para serem MENORES
        Dimension tamanhoCampo = new Dimension(180, 25);
        txtCpf.setPreferredSize(tamanhoCampo);
        txtNome.setPreferredSize(tamanhoCampo);
        comboCargo.setPreferredSize(tamanhoCampo);
        txtTelefone.setPreferredSize(tamanhoCampo);
        txtEmail.setPreferredSize(tamanhoCampo);
        txtSenha.setPreferredSize(tamanhoCampo);

        // Fontes menores
        Font fonteCampo = new Font("Arial", Font.PLAIN, 12);
        txtCpf.setFont(fonteCampo);
        txtNome.setFont(fonteCampo);
        comboCargo.setFont(fonteCampo);
        txtTelefone.setFont(fonteCampo);
        txtEmail.setFont(fonteCampo);
        txtSenha.setFont(fonteCampo);

        // Labels menores
        Font fonteLabel = new Font("Arial", Font.PLAIN, 12);

        // Adicionar ao painel
        panelCampos.add(new JLabel("CPF:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtCpf);
        panelCampos.add(new JLabel("Nome:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtNome);
        panelCampos.add(new JLabel("Cargo:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(comboCargo);
        panelCampos.add(new JLabel("Telefone:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtTelefone);
        panelCampos.add(new JLabel("Email:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtEmail);
        panelCampos.add(new JLabel("Senha:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtSenha);

        // Painel de botões
        JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.setPreferredSize(new Dimension(90, 30));
        btnSalvar.setFont(new Font("Arial", Font.PLAIN, 12));
        btnSalvar.setBackground(new Color(0, 100, 200));
        btnSalvar.setForeground(Color.WHITE);
        btnSalvar.setFocusPainted(false);

        JButton btnCancelar = new JButton("Cancelar");
        btnCancelar.setPreferredSize(new Dimension(90, 30));
        btnCancelar.setFont(new Font("Arial", Font.PLAIN, 12));
        btnCancelar.setBackground(new Color(108, 117, 125));
        btnCancelar.setForeground(Color.WHITE);
        btnCancelar.setFocusPainted(false);

        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnCancelar);

        // Adicionar ao painel principal
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        panelPrincipal.add(panelCampos, gbc);

        gbc.gridy = 1;
        panelPrincipal.add(panelBotoes, gbc);

        addFrame.add(panelPrincipal, BorderLayout.CENTER);

        // --- AÇÕES (LÓGICA MANTIDA INTACTA) ---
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

        btnCancelar.addActionListener(e -> addFrame.dispose());
        addFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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
            listFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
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

            JFrame editFrame = new JFrame("Editar Funcionário");
            editFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            editFrame.setLayout(new BorderLayout());
            editFrame.setLocationRelativeTo(null);

            // Painel principal centralizado
            JPanel panelPrincipal = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 10, 5, 10);

            // Painel interno para os campos
            JPanel panelCampos = new JPanel(new GridLayout(6, 2, 10, 10));
            panelCampos.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(10, 10, 10, 10),
                    "Editar Informações do Funcionário",
                    TitledBorder.CENTER,
                    TitledBorder.TOP,
                    new Font("Arial", Font.BOLD, 14),
                    new Color(0, 70, 140)
            ));

            // Campos
            JTextField txtCpfFixo = new JTextField(f.getCpf());
            txtCpfFixo.setEditable(false);
            txtCpfFixo.setBackground(Color.LIGHT_GRAY);

            JTextField txtNome = new JTextField(f.getNome());
            JComboBox<String> comboCargo = new JComboBox<>(controller.getListaCargos());
            comboCargo.setSelectedItem(f.getCargo());

            JTextField txtTelefone = new JTextField(f.getTelefone());
            JTextField txtEmail = new JTextField(f.getEmail());
            JPasswordField txtSenha = new JPasswordField(f.getSenha());

            // Configurar campos para serem MENORES
            Dimension tamanhoCampo = new Dimension(180, 25);
            txtCpfFixo.setPreferredSize(tamanhoCampo);
            txtNome.setPreferredSize(tamanhoCampo);
            comboCargo.setPreferredSize(tamanhoCampo);
            txtTelefone.setPreferredSize(tamanhoCampo);
            txtEmail.setPreferredSize(tamanhoCampo);
            txtSenha.setPreferredSize(tamanhoCampo);

            // Fontes menores
            Font fonteCampo = new Font("Arial", Font.PLAIN, 12);
            txtCpfFixo.setFont(fonteCampo);
            txtNome.setFont(fonteCampo);
            comboCargo.setFont(fonteCampo);
            txtTelefone.setFont(fonteCampo);
            txtEmail.setFont(fonteCampo);
            txtSenha.setFont(fonteCampo);

            // Labels menores
            Font fonteLabel = new Font("Arial", Font.PLAIN, 12);

            // Adicionar ao painel
            panelCampos.add(new JLabel("CPF (somente leitura):") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtCpfFixo);
            panelCampos.add(new JLabel("Nome:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtNome);
            panelCampos.add(new JLabel("Cargo:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(comboCargo);
            panelCampos.add(new JLabel("Telefone:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtTelefone);
            panelCampos.add(new JLabel("Email:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtEmail);
            panelCampos.add(new JLabel("Senha:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtSenha);

            // Painel de botões
            JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));

            JButton btnAtualizar = new JButton("Atualizar");
            btnAtualizar.setPreferredSize(new Dimension(90, 30));
            btnAtualizar.setFont(new Font("Arial", Font.PLAIN, 12));
            btnAtualizar.setBackground(new Color(0, 100, 200));
            btnAtualizar.setForeground(Color.WHITE);
            btnAtualizar.setFocusPainted(false);

            JButton btnCancelar = new JButton("Cancelar");
            btnCancelar.setPreferredSize(new Dimension(90, 30));
            btnCancelar.setFont(new Font("Arial", Font.PLAIN, 12));
            btnCancelar.setBackground(new Color(108, 117, 125));
            btnCancelar.setForeground(Color.WHITE);
            btnCancelar.setFocusPainted(false);

            panelBotoes.add(btnAtualizar);
            panelBotoes.add(btnCancelar);

            // Adicionar ao painel principal
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            panelPrincipal.add(panelCampos, gbc);

            gbc.gridy = 1;
            panelPrincipal.add(panelBotoes, gbc);

            editFrame.add(panelPrincipal, BorderLayout.CENTER);

            // --- AÇÕES (LÓGICA MANTIDA INTACTA) ---
            btnAtualizar.addActionListener(e -> {
                try {
                    f.setNome(txtNome.getText());
                    f.setCargo((String) comboCargo.getSelectedItem());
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

            btnCancelar.addActionListener(e -> editFrame.dispose());
            editFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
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