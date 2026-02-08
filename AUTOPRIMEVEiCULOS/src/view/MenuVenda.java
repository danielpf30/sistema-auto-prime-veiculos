package view;

import controller.ClienteController;
import controller.FuncionarioController;
import controller.VeiculoController;
import controller.VendaController;
import model.Veiculo;
import model.Venda;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.Vector;

public class MenuVenda extends JFrame {

    private VendaController vendaController;
    private VeiculoController veiculoController;
    private ClienteController clienteController;
    private FuncionarioController funcionarioController;

    public MenuVenda() {
        super("Vendas - AUTO PRIME LTDA");

        try {
            vendaController = new VendaController();
            veiculoController = new VeiculoController();
            clienteController = new ClienteController();
            funcionarioController = new FuncionarioController();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro ao iniciar controladores: " + e.getMessage());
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
        JLabel titulo = new JLabel("GESTÃO DE VENDAS", SwingConstants.CENTER);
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
        JButton btnNovaVenda = criarBotaoAzul("Registrar Nova Venda");
        JButton btnRelatorio = criarBotaoAzul("Relatório de Vendas");
        JButton btnSair = criarBotaoVermelho("Fechar Janela");

        // Adicionar botões ao painel com espaçamento
        panelCentral.add(btnNovaVenda);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnRelatorio);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));
        panelCentral.add(btnSair);

        // Mensagem informativa
        JLabel infoLabel = new JLabel("<html><center>Sistema de Gerenciamento de Vendas<br>Selecione uma operação</center></html>", SwingConstants.CENTER);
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

        // Ações (Mantidas intactas)
        btnNovaVenda.addActionListener(e -> abrirTelaNovaVenda());
        btnRelatorio.addActionListener(e -> abrirRelatorio());
        btnSair.addActionListener(e -> dispose());
    }

    // Métodos Visuais (padronizados)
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

    private void abrirTelaNovaVenda() {
        try {
            Set<Veiculo> disponiveis = veiculoController.listarDisponiveis();
            if (disponiveis == null || disponiveis.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Atenção: Não há veículos disponíveis para venda no estoque!");
                return;
            }

            JFrame frameVenda = new JFrame("Registrar Nova Venda");
            frameVenda.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frameVenda.setLayout(new BorderLayout());
            frameVenda.setLocationRelativeTo(null);

            // Painel principal centralizado
            JPanel panelPrincipal = new JPanel(new GridBagLayout());
            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 10, 5, 10);

            // Painel interno para os campos
            JPanel panelCampos = new JPanel(new GridLayout(4, 2, 10, 10));
            panelCampos.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createEmptyBorder(10, 10, 10, 10),
                    "Informações da Venda",
                    TitledBorder.CENTER,
                    TitledBorder.TOP,
                    new Font("Arial", Font.BOLD, 14),
                    new Color(0, 70, 140)
            ));

            // Campos
            JComboBox<Veiculo> comboVeiculos = new JComboBox<>();
            for (Veiculo v : disponiveis) {
                comboVeiculos.addItem(v);
            }

            JTextField txtCpfCliente = new JTextField();
            JTextField txtCpfVendedor = new JTextField();
            JTextField txtValorFinal = new JTextField();

            // Atualizar valor automaticamente ao selecionar veículo
            comboVeiculos.addActionListener(e -> {
                Veiculo v = (Veiculo) comboVeiculos.getSelectedItem();
                if (v != null) {
                    txtValorFinal.setText(String.format("%.2f", v.getPreco()));
                }
            });

            // Configurar campos para serem MENORES
            Dimension tamanhoCampo = new Dimension(180, 25);
            comboVeiculos.setPreferredSize(tamanhoCampo);
            txtCpfCliente.setPreferredSize(tamanhoCampo);
            txtCpfVendedor.setPreferredSize(tamanhoCampo);
            txtValorFinal.setPreferredSize(tamanhoCampo);

            // Fontes menores
            Font fonteCampo = new Font("Arial", Font.PLAIN, 12);
            comboVeiculos.setFont(fonteCampo);
            txtCpfCliente.setFont(fonteCampo);
            txtCpfVendedor.setFont(fonteCampo);
            txtValorFinal.setFont(fonteCampo);

            // Labels menores
            Font fonteLabel = new Font("Arial", Font.PLAIN, 12);

            // Adicionar ao painel
            panelCampos.add(new JLabel("Veículo:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(comboVeiculos);
            panelCampos.add(new JLabel("CPF do Cliente:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtCpfCliente);
            panelCampos.add(new JLabel("CPF do Vendedor:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtCpfVendedor);
            panelCampos.add(new JLabel("Valor Final (R$):") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtValorFinal);

            // Painel de botões
            JPanel panelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));

            JButton btnFinalizar = new JButton("Confirmar");
            btnFinalizar.setPreferredSize(new Dimension(90, 30));
            btnFinalizar.setFont(new Font("Arial", Font.PLAIN, 12));
            btnFinalizar.setBackground(new Color(0, 100, 200));
            btnFinalizar.setForeground(Color.WHITE);
            btnFinalizar.setFocusPainted(false);

            JButton btnCancelar = new JButton("Cancelar");
            btnCancelar.setPreferredSize(new Dimension(90, 30));
            btnCancelar.setFont(new Font("Arial", Font.PLAIN, 12));
            btnCancelar.setBackground(new Color(108, 117, 125));
            btnCancelar.setForeground(Color.WHITE);
            btnCancelar.setFocusPainted(false);

            panelBotoes.add(btnFinalizar);
            panelBotoes.add(btnCancelar);

            // Adicionar ao painel principal
            gbc.gridx = 0;
            gbc.gridy = 0;
            gbc.anchor = GridBagConstraints.CENTER;
            panelPrincipal.add(panelCampos, gbc);

            gbc.gridy = 1;
            panelPrincipal.add(panelBotoes, gbc);

            frameVenda.add(panelPrincipal, BorderLayout.CENTER);

            // --- AÇÕES (LÓGICA MANTIDA INTACTA) ---
            btnFinalizar.addActionListener(e -> {
                try {
                    Veiculo veiculoSelecionado = (Veiculo) comboVeiculos.getSelectedItem();
                    if (veiculoSelecionado == null) {
                        throw new Exception("Selecione um veículo válido.");
                    }
                    if (txtValorFinal.getText().isEmpty()) {
                        throw new Exception("O valor da venda é obrigatório.");
                    }

                    double valor = Double.parseDouble(txtValorFinal.getText().replace(",", "."));

                    vendaController.registrarVenda(
                            veiculoSelecionado.getPlaca(),
                            txtCpfCliente.getText(),
                            txtCpfVendedor.getText(),
                            valor
                    );

                    JOptionPane.showMessageDialog(frameVenda, "✅ Venda realizada com sucesso!");
                    frameVenda.dispose();

                } catch (NumberFormatException nf) {
                    JOptionPane.showMessageDialog(frameVenda, "Erro: O Valor deve ser um número válido.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frameVenda, "Erro ao vender: " + ex.getMessage());
                }
            });

            btnCancelar.addActionListener(e -> frameVenda.dispose());
            frameVenda.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

            // Preencher valor inicial
            if (comboVeiculos.getItemCount() > 0) {
                comboVeiculos.setSelectedIndex(0);
            }

            frameVenda.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar veículos: " + ex.getMessage());
        }
    }


    private void abrirRelatorio() {
        try {
            Set<Venda> vendas = vendaController.listarVendas();

            String[] colunas = {"Data", "Veículo", "Placa", "Cliente", "Vendedor", "Valor (R$)"};
            Vector<String> headers = new Vector<>();
            for(String c : colunas) headers.add(c);

            Vector<Vector<String>> dados = new Vector<>();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            double totalCaixa = 0;

            for (Venda v : vendas) {
                Vector<String> linha = new Vector<>();
                linha.add(v.dataVenda().format(fmt));
                linha.add(v.getVeiculo().getModelo());
                linha.add(v.getVeiculo().getPlaca());
                linha.add(v.getCliente().getNome());
                linha.add(v.getFuncionario().getNome());
                linha.add(String.format("%.2f", v.getValor()));

                dados.add(linha);
                totalCaixa += v.getValor();
            }

            JTable tabela = new JTable(dados, headers);
            JScrollPane scroll = new JScrollPane(tabela);

            JFrame frameRel = new JFrame("Relatório de Vendas");
            frameRel.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frameRel.setLayout(new BorderLayout());

            JLabel lblTotal = new JLabel("TOTAL VENDIDO: R$ " + String.format("%.2f", totalCaixa));
            lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
            lblTotal.setForeground(new Color(0, 100, 0));
            lblTotal.setBorder(new EmptyBorder(10, 10, 10, 10));

            frameRel.add(scroll, BorderLayout.CENTER);
            frameRel.add(lblTotal, BorderLayout.SOUTH);
            frameRel.setLocationRelativeTo(null);
            frameRel.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar vendas: " + ex.getMessage());
        }
    }
}