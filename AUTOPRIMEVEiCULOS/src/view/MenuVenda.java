package view;

import controller.ClienteController;
import controller.FuncionarioController;
import controller.VeiculoController;
import controller.VendaController;
import model.Veiculo;
import model.Venda;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.format.DateTimeFormatter;
import java.util.Set;
import java.util.Vector;

public class MenuVenda extends JFrame {

    private VendaController vendaController;
    private VeiculoController veiculoController;
    // Controladores auxiliares para validar se CPF existe antes de tentar vender
    private ClienteController clienteController;
    private FuncionarioController funcionarioController;

    public MenuVenda() {
        super("Ponto de Venda (PDV) - AUTO PRIME LTDA");

        try {
            vendaController = new VendaController();
            veiculoController = new VeiculoController();
            // Inicialize os outros controllers aqui se já existirem:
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

        // --- LAYOUT ---
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBorder(new EmptyBorder(20, 40, 20, 40));

        // Títulos
        JLabel titulo = new JLabel("CAIXA E VENDAS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 28));
        titulo.setForeground(new Color(34, 139, 34)); // Verde Escuro (Dinheiro)
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("REGISTRO DE TRANSAÇÕES", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(Color.GRAY);
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelCentral.add(titulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 10)));
        panelCentral.add(subtitulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));

        // Botões Grandes
        JButton btnNovaVenda = criarBotaoVerde("💰 REGISTRAR NOVA VENDA");
        JButton btnRelatorio = criarBotaoAzul("📄 Relatório de Vendas");
        JButton btnSair = criarBotaoVermelho("Fechar Caixa");

        panelCentral.add(btnNovaVenda);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 20)));
        panelCentral.add(btnRelatorio);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));
        panelCentral.add(btnSair);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.CENTER;
        add(panelCentral, gbc);

        // --- AÇÕES ---
        btnNovaVenda.addActionListener(e -> abrirTelaNovaVenda());
        btnRelatorio.addActionListener(e -> abrirRelatorio());
        btnSair.addActionListener(e -> dispose());
    }

    // --- TELA DE CADASTRO DE VENDA ---
    private void abrirTelaNovaVenda() {
        JFrame frameVenda = new JFrame("Registrar Nova Venda");
        frameVenda.setSize(600, 500);
        frameVenda.setLayout(new BorderLayout());
        frameVenda.setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(6, 2, 10, 10)); // Aumentei para caber avisos
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // 1. COMBOBOX DIRETO COM O OBJETO VEICULO
        JComboBox<Veiculo> comboVeiculos = new JComboBox<>();

        // Campo de Texto para Valor
        JTextField txtValorFinal = new JTextField();

        // 2. CARREGAR DADOS COM SEGURANÇA
        try {
            Set<Veiculo> disponiveis = veiculoController.listarDisponiveis();

            // SE A LISTA ESTIVER VAZIA, AVISA O USUÁRIO
            if (disponiveis == null || disponiveis.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Atenção: Não há veículos disponíveis para venda no estoque!");
                return; // Nem abre a tela se não tiver carro
            }

            // PREENCHE O COMBOBOX
            for (Veiculo v : disponiveis) {
                comboVeiculos.addItem(v); // O Java vai usar o toString() do Veiculo para exibir
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar veículos: " + ex.getMessage());
            return;
        }

        JTextField txtCpfCliente = new JTextField();
        JTextField txtCpfVendedor = new JTextField();

        // 3. AÇÃO: QUANDO SELECIONAR UM CARRO, ATUALIZA O PREÇO AUTOMATICAMENTE
        comboVeiculos.addActionListener(e -> {
            Veiculo v = (Veiculo) comboVeiculos.getSelectedItem();
            if (v != null) {
                // Preenche o campo de valor com o preço do carro
                txtValorFinal.setText(String.valueOf(v.getPreco()));
            }
        });

        // Força a atualização do preço para o primeiro item da lista logo que abre
        if (comboVeiculos.getItemCount() > 0) {
            comboVeiculos.setSelectedIndex(0);
        }

        // Adiciona Campos na Tela
        p.add(new JLabel("Selecione o Veículo:")); p.add(comboVeiculos);
        p.add(new JLabel("CPF do Cliente:")); p.add(txtCpfCliente);
        p.add(new JLabel("CPF do Vendedor:")); p.add(txtCpfVendedor);
        p.add(new JLabel("Valor Final (R$):")); p.add(txtValorFinal);

        JButton btnFinalizar = new JButton("CONFIRMAR VENDA 💰");
        btnFinalizar.setBackground(new Color(34, 139, 34));
        btnFinalizar.setForeground(Color.WHITE);
        btnFinalizar.setFont(new Font("Arial", Font.BOLD, 14));

        frameVenda.add(p, BorderLayout.CENTER);
        frameVenda.add(btnFinalizar, BorderLayout.SOUTH);

        // 4. AÇÃO DO BOTÃO SALVAR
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

                // CHAMADA AO CONTROLLER
                vendaController.registrarVenda(
                        veiculoSelecionado.getPlaca(), // Pega a placa do objeto selecionado
                        txtCpfCliente.getText(),
                        txtCpfVendedor.getText(),
                        valor
                );

                JOptionPane.showMessageDialog(frameVenda, "✅ Venda realizada com sucesso!\nVeículo: " + veiculoSelecionado.getModelo());
                frameVenda.dispose(); // Fecha a janelinha de venda

            } catch (NumberFormatException nf) {
                JOptionPane.showMessageDialog(frameVenda, "Erro: O Valor deve ser um número válido.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frameVenda, "Erro ao vender: " + ex.getMessage());
            }
        });

        frameVenda.setVisible(true);
    }

    // --- RELATÓRIO DE VENDAS ---
    private void abrirRelatorio() {
        try {
            Set<Venda> vendas = vendaController.listarVendas();

            // Cabeçalho da Tabela
            String[] colunas = {"Data", "Veículo", "Placa", "Cliente", "Vendedor", "Valor (R$)"};
            // Modelo da Tabela
            Vector<String> headers = new Vector<>();
            for(String c : colunas) headers.add(c);

            Vector<Vector<String>> dados = new Vector<>();
            DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            double totalCaixa = 0;

            for (Venda v : vendas) {
                Vector<String> linha = new Vector<>();
                linha.add(v.dataVenda().format(fmt)); // Ajuste se seu getter for getDataVenda()
                linha.add(v.getVeiculo().getModelo());
                linha.add(v.getVeiculo().getPlaca());
                linha.add(v.getCliente().getNome());
                linha.add(v.getFuncionario().getNome());
                linha.add(String.format("%.2f", v.getValor())); // Ajuste se for getValorFinal()

                dados.add(linha);
                totalCaixa += v.getValor();
            }

            JTable tabela = new JTable(dados, headers);
            JScrollPane scroll = new JScrollPane(tabela);

            JFrame frameRel = new JFrame("Relatório Financeiro");
            frameRel.setSize(800, 600);
            frameRel.setLayout(new BorderLayout());

            JLabel lblTotal = new JLabel("  TOTAL VENDIDO: R$ " + String.format("%.2f", totalCaixa));
            lblTotal.setFont(new Font("Arial", Font.BOLD, 18));
            lblTotal.setForeground(new Color(0, 100, 0));
            lblTotal.setBorder(new EmptyBorder(10, 10, 10, 10));

            frameRel.add(scroll, BorderLayout.CENTER);
            frameRel.add(lblTotal, BorderLayout.SOUTH);
            frameRel.setLocationRelativeTo(null);
            frameRel.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar veículos: " + ex.getMessage());
            return;
        }
    }

    // --- MÉTODOS VISUAIS ---
    private JButton criarBotaoVerde(String texto) {
        JButton btn = new JButton(texto);
        estilizarBotao(btn, new Color(34, 139, 34));
        btn.setPreferredSize(new Dimension(300, 60)); // Botão maior
        return btn;
    }

    private JButton criarBotaoAzul(String texto) {
        JButton btn = new JButton(texto);
        estilizarBotao(btn, new Color(0, 100, 200));
        return btn;
    }

    private JButton criarBotaoVermelho(String texto) {
        JButton btn = new JButton(texto);
        estilizarBotao(btn, new Color(200, 50, 50));
        return btn;
    }

    private void estilizarBotao(JButton btn, Color cor) {
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(cor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(300, 50));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // --- CLASSE AUXILIAR PARA O COMBOBOX ---
    // Serve para guardar o objeto Veiculo mas mostrar apenas o Nome na lista
    private class VeiculoItem {
        Veiculo veiculo;
        public VeiculoItem(Veiculo v) { this.veiculo = v; }

        @Override
        public String toString() {
            // O que vai aparecer escrito na lista
            return veiculo.getModelo() + " - " + veiculo.getPlaca() + " (R$ " + veiculo.getPreco() + ")";
        }
    }
}