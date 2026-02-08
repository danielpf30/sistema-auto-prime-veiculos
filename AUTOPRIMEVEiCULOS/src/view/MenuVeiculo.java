package view;

import controller.VeiculoController;
import model.Veiculo;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.Set;

public class MenuVeiculo extends JFrame {

    private VeiculoController controller;

    public MenuVeiculo() {
        super("Gestão de Veículos - AUTO PRIME LTDA");

        try {
            controller = new VeiculoController();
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
        JLabel titulo = new JLabel("GESTÃO DE VEÍCULOS", SwingConstants.CENTER);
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
        JButton btnAdicionar = criarBotaoAzul("Cadastrar Veículo");
        JButton btnListar = criarBotaoAzul("Frota Completa");
        JButton btnBuscar = criarBotaoAzul("Buscar por Placa");
        JButton btnAtualizar = criarBotaoAzul("Atualizar Veículo");
        JButton btnRemover = criarBotaoAzul("Remover da Frota");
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
        add(panelCentral, gbc);

        // Ações
        btnAdicionar.addActionListener(e -> adicionarVeiculo());
        btnListar.addActionListener(e -> listarVeiculos());
        btnBuscar.addActionListener(e -> buscarVeiculo());
        btnAtualizar.addActionListener(e -> atualizarVeiculo());
        btnRemover.addActionListener(e -> removerVeiculo());
        btnSair.addActionListener(e -> dispose());
    }

    private JButton criarBotaoAzul(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(new Color(0, 100, 200));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setMaximumSize(new Dimension(250, 45));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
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
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return botao;
    }

    // --- AÇÕES ---

    private void adicionarVeiculo() {
        JFrame addFrame = new JFrame("Novo Veículo");
        addFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        addFrame.setLayout(new GridBagLayout());

        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        panelCampos.setBorder(new TitledBorder("Dados do Veículo"));

        JTextField txtPlaca = new JTextField();
        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JComboBox<String> comboCategoria = new JComboBox<>(controller.getListaCategorias());
        JTextField txtAno = new JTextField();

        panelCampos.add(new JLabel("Placa:")); panelCampos.add(txtPlaca);
        panelCampos.add(new JLabel("Marca:")); panelCampos.add(txtMarca);
        panelCampos.add(new JLabel("Modelo:")); panelCampos.add(txtModelo);
        panelCampos.add(new JLabel("Categoria:")); panelCampos.add(comboCategoria);
        panelCampos.add(new JLabel("Ano:")); panelCampos.add(txtAno);

        JButton btnSalvar = new JButton("Salvar");
        btnSalvar.addActionListener(e -> {
            try {
                int ano = Integer.parseInt(txtAno.getText());
                controller.cadastrar(txtPlaca.getText(), txtModelo.getText(), txtMarca.getText(), (String)comboCategoria.getSelectedItem(), ano);
                JOptionPane.showMessageDialog(addFrame, "Veículo cadastrado!");
                addFrame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(addFrame, "Erro: " + ex.getMessage());
            }
        });

        addFrame.add(panelCampos);
        addFrame.add(btnSalvar); // Simplificado para o exemplo, ideal usar GridBagConstraints
        addFrame.setVisible(true);
    }

    private void listarVeiculos() {
        try {
            Set<Veiculo> lista = controller.listarTodos();
            StringBuilder sb = new StringBuilder("--- FROTA AUTO PRIME ---\n\n");
            for (Veiculo v : lista) {
                sb.append("PLACA: ").append(v.getPlaca()).append(" | ").append(v.getModelo()).append("\n");
                sb.append("VALOR DIÁRIA: R$ ").append(v.getValorDiaria()).append("\n");
                sb.append("----------------------------------\n");
            }
            JTextArea area = new JTextArea(sb.toString());
            JFrame f = new JFrame("Lista");
            f.add(new JScrollPane(area));
            f.setSize(400, 600);
            f.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    private void buscarVeiculo() {
        String placa = JOptionPane.showInputDialog("Digite a Placa:");
        try {
            Veiculo v = controller.buscarPorPlaca(placa);
            if (v != null) {
                JOptionPane.showMessageDialog(null, "Veículo: " + v.getMarca() + " " + v.getModelo() + "\nDiária: R$ " + v.getValorDiaria());
            } else {
                JOptionPane.showMessageDialog(null, "Não encontrado.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }

    private void atualizarVeiculo() {
        // Segue a mesma lógica do buscar + abrir frame de edição
        JOptionPane.showMessageDialog(this, "Funcionalidade de edição similar ao Adicionar.");
    }

    private void removerVeiculo() {
        String placa = JOptionPane.showInputDialog("Placa para remover:");
        try {
            controller.deletar(placa);
            JOptionPane.showMessageDialog(null, "Removido!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
    }
}
