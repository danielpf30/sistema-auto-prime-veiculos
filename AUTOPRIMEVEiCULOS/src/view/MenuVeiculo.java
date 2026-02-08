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
        super("Gestão de Frota - AUTO PRIME LTDA");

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

        // Botões (Seguindo o padrão azul/vermelho que você enviou)
        JButton btnAdicionar = criarBotaoAzul("Cadastrar Veículo");
        JButton btnListar = criarBotaoAzul("Ver Frota Completa");
        JButton btnBuscar = criarBotaoAzul("Buscar por Placa");
        JButton btnAtualizar = criarBotaoAzul("Editar Veículo");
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

    // --- Métodos Visuais (Padrão de Cores e Efeitos) ---
    private JButton criarBotaoAzul(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(new Color(0, 100, 200));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(250, 45));
        return botao;
    }

    private JButton criarBotaoVermelho(String texto) {
        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(new Color(200, 50, 50));
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(250, 45));
        return botao;
    }

    // --- AÇÕES DO MENU ---

    private void adicionarVeiculo() {
        JFrame addFrame = new JFrame("Cadastrar Novo Veículo");
        addFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        addFrame.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);

        JPanel panelCampos = new JPanel(new GridLayout(5, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createTitledBorder(null, "Informações Técnicas", TitledBorder.CENTER, TitledBorder.TOP, new Font("Arial", Font.BOLD, 14), new Color(0, 70, 140)));

        JTextField txtPlaca = new JTextField();
        JTextField txtMarca = new JTextField();
        JTextField txtModelo = new JTextField();
        JComboBox<String> comboCategoria = new JComboBox<>(controller.getListaCategorias());
        JTextField txtAno = new JTextField();

        panelCampos.add(new JLabel("Placa:")); panelCampos.add(txtPlaca);
        panelCampos.add(new JLabel("Marca:")); panelCampos.add(txtMarca);
        panelCampos.add(new JLabel("Modelo:")); panelCampos.add(txtModelo);
        panelCampos.add(new JLabel("Categoria:")); panelCampos.add(comboCategoria);
        panelCampos.add(new JLabel("Ano (Ex: 2024):")); panelCampos.add(txtAno);

        JPanel panelBotoes = new JPanel(new FlowLayout());
        JButton btnSalvar = new JButton("Salvar");
        JButton btnCancelar = new JButton("Cancelar");
        panelBotoes.add(btnSalvar);
        panelBotoes.add(btnCancelar);

        gbc.gridy = 0; addFrame.add(panelCampos, gbc);
        gbc.gridy = 1; addFrame.add(panelBotoes, gbc);

        btnSalvar.addActionListener(e -> {
            try {
                int ano = Integer.parseInt(txtAno.getText());
                controller.cadastrar(txtPlaca.getText(), txtModelo.getText(), txtMarca.getText(), (String)comboCategoria.getSelectedItem(), ano);
                JOptionPane.showMessageDialog(addFrame, "Veículo cadastrado e disponível para locação!");
                addFrame.dispose();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(addFrame, "Erro: Verifique os dados. " + ex.getMessage());
            }
        });

        btnCancelar.addActionListener(e -> addFrame.dispose());
        addFrame.setVisible(true);
    }

    private void listarVeiculos() {
        try {
            Set<Veiculo> lista = controller.listarTodos();
            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 14));

            if (lista.isEmpty()) {
                area.setText("\n  Frota vazia.");
            } else {
                for (Veiculo v : lista) {
                    String status = v.isDisponivel() ? "[DISPONÍVEL]" : "[ALUGADO]";
                    area.append(String.format(" %s | %s %s (%d)\n", v.getPlaca(), v.getMarca(), v.getModelo(), v.getAno()));
                    area.append(String.format(" PREÇO: R$ %.2f | STATUS: %s\n", v.getPreco(), status));
                    area.append(" --------------------------------------------------\n");
                }
            }

            JFrame listFrame = new JFrame("Frota Completa");
            listFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            listFrame.add(new JScrollPane(area));
            listFrame.setLocationRelativeTo(null);
            listFrame.setVisible(true);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

    private void buscarVeiculo() {
        String placa = JOptionPane.showInputDialog("Digite a placa para busca:");
        if (placa == null || placa.isEmpty()) return;

        try {
            Veiculo v = controller.buscarPorPlaca(placa);
            if (v != null) {
                String status = v.isDisponivel() ? "Disponível" : "Alugado";
                String msg = "Placa: " + v.getPlaca() + "\nVeículo: " + v.getMarca() + " " + v.getModelo() +
                        "\nAno: " + v.getAno() + "\nPreço Diária: R$ " + v.getPreco() + "\nStatus: " + status;
                JOptionPane.showMessageDialog(null, msg);
            } else {
                JOptionPane.showMessageDialog(null, "Veículo com placa " + placa + " não encontrado.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

    private void atualizarVeiculo() {
        String placa = JOptionPane.showInputDialog("Placa do veículo para editar:");
        if (placa == null || placa.isEmpty()) return;

        try {
            Veiculo v = controller.buscarPorPlaca(placa);
            if (v == null) {
                JOptionPane.showMessageDialog(null, "Não encontrado.");
                return;
            }

            // Abre formulário similar ao adicionar, mas com dados preenchidos
            JFrame editFrame = new JFrame("Editar Veículo");
            editFrame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            editFrame.setLayout(new GridBagLayout());

            // Reutilizando lógica de campos...
            JTextField txtModelo = new JTextField(v.getModelo());
            JTextField txtMarca = new JTextField(v.getMarca());
            JTextField txtAno = new JTextField(String.valueOf(v.getAno()));
            JComboBox<String> comboCat = new JComboBox<>(controller.getListaCategorias());
            JCheckBox checkDisp = new JCheckBox("Disponível para locação", v.isDisponivel());

            JPanel p = new JPanel(new GridLayout(5, 2, 10, 10));
            p.add(new JLabel("Modelo:")); p.add(txtModelo);
            p.add(new JLabel("Marca:")); p.add(txtMarca);
            p.add(new JLabel("Ano:")); p.add(txtAno);
            p.add(new JLabel("Categoria:")); p.add(comboCat);
            p.add(new JLabel("Status:")); p.add(checkDisp);

            JButton btnAtt = new JButton("Salvar Alterações");
            btnAtt.addActionListener(e -> {
                try {
                    v.setModelo(txtModelo.getText());
                    v.setMarca(txtMarca.getText());
                    v.setAno(Integer.parseInt(txtAno.getText()));
                    v.setDisponivel(checkDisp.isSelected());

                    // Nota: O Controller/Service cuidará de atualizar o preco se a categoria mudar
                    controller.atualizar(v);
                    JOptionPane.showMessageDialog(editFrame, "Veículo atualizado!");
                    editFrame.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(editFrame, "Erro ao atualizar.");
                }
            });

            GridBagConstraints c = new GridBagConstraints();
            c.gridy = 0; editFrame.add(p, c);
            c.gridy = 1; editFrame.add(btnAtt, c);
            editFrame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

    private void removerVeiculo() {
        String placa = JOptionPane.showInputDialog("Placa para remover da frota:");
        if (placa == null || placa.isEmpty()) return;

        int confirm = JOptionPane.showConfirmDialog(null, "Deseja realmente excluir o veículo " + placa + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                controller.deletar(placa);
                JOptionPane.showMessageDialog(null, "Veículo removido com sucesso!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
            }
        }
    }
}