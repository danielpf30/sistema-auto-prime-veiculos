package view;

import controller.VeiculoController;
import controller.FuncionarioController;
import model.Veiculo;
import model.Funcionario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.util.Set;

public class MenuVeiculo extends JFrame {

    private VeiculoController veiculoController;
    private FuncionarioController authController;

    public MenuVeiculo() {
        super("Gestão de Veículos - AUTO PRIME LTDA");

        try {
            veiculoController = new VeiculoController();
            authController = new FuncionarioController();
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
        JButton btnListar = criarBotaoAzul("Ver Todos os Veículos");
        JButton btnBuscar = criarBotaoAzul("Buscar por Placa");
        JButton btnAdicionar = criarBotaoAzul("Cadastrar Novo Veículo");
        JButton btnAtualizar = criarBotaoAzul("Editar Veículo");
        JButton btnStatus = criarBotaoAzul("Alterar Status");
        JButton btnRemover = criarBotaoAzul("Remover da Frota");
        JButton btnSair = criarBotaoVermelho("Fechar Janela");

        // Adicionar botões ao painel com espaçamento
        panelCentral.add(btnListar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnBuscar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnAdicionar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnAtualizar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnStatus);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnRemover);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));
        panelCentral.add(btnSair);

        // Mensagem informativa
        JLabel infoLabel = new JLabel("<html><center>Sistema de Gerenciamento de Veículos<br>Selecione uma operação</center></html>", SwingConstants.CENTER);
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
        btnListar.addActionListener(e -> listarVeiculos());
        btnBuscar.addActionListener(e -> buscarVeiculo());
        btnSair.addActionListener(e -> dispose());

        // Ações que exigem LOGIN
        btnAdicionar.addActionListener(e -> {
            if (validarAcessoFuncionario()) adicionarVeiculo();
        });
        btnAtualizar.addActionListener(e -> {
            if (validarAcessoFuncionario()) atualizarVeiculo();
        });
        btnStatus.addActionListener(e -> {
            if (validarAcessoFuncionario()) alterarStatusVeiculo();
        });
        btnRemover.addActionListener(e -> {
            if (validarAcessoFuncionario()) removerVeiculo();
        });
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


    private boolean validarAcessoFuncionario() {
        JPanel panelLogin = new JPanel(new GridLayout(2, 2, 5, 5));
        JTextField txtEmail = new JTextField();
        JPasswordField txtSenha = new JPasswordField();

        panelLogin.add(new JLabel("Email Funcionário:")); panelLogin.add(txtEmail);
        panelLogin.add(new JLabel("Senha:")); panelLogin.add(txtSenha);

        int result = JOptionPane.showConfirmDialog(null, panelLogin,
                "Autenticação Necessária", JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                Funcionario f = authController.autenticar(txtEmail.getText(), new String(txtSenha.getPassword()));
                if (f != null) {
                    return true;
                } else {
                    JOptionPane.showMessageDialog(null, "Acesso Negado! Credenciais inválidas.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro na validação: " + ex.getMessage());
            }
        }
        return false;
    }


    //  ADICIONAR VEÍCULO (padronizado)
    private void adicionarVeiculo() {
        JFrame addFrame = new JFrame("Adicionar Veículo");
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
                "Informações do Veículo",
                TitledBorder.CENTER,
                TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 14),
                new Color(0, 70, 140)
        ));

        // Campos
        JTextField txtPlaca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtMarca = new JTextField();
        JTextField txtAno = new JTextField();
        JTextField txtPreco = new JTextField();
        JTextField txtCor = new JTextField();

        // Configurar campos para serem MENORES
        Dimension tamanhoCampo = new Dimension(180, 25);
        txtPlaca.setPreferredSize(tamanhoCampo);
        txtModelo.setPreferredSize(tamanhoCampo);
        txtMarca.setPreferredSize(tamanhoCampo);
        txtAno.setPreferredSize(tamanhoCampo);
        txtPreco.setPreferredSize(tamanhoCampo);
        txtCor.setPreferredSize(tamanhoCampo);

        // Fontes menores
        Font fonteCampo = new Font("Arial", Font.PLAIN, 12);
        txtPlaca.setFont(fonteCampo);
        txtModelo.setFont(fonteCampo);
        txtMarca.setFont(fonteCampo);
        txtAno.setFont(fonteCampo);
        txtPreco.setFont(fonteCampo);
        txtCor.setFont(fonteCampo);

        // Labels menores
        Font fonteLabel = new Font("Arial", Font.PLAIN, 12);

        // Adicionar ao painel
        panelCampos.add(new JLabel("Placa:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtPlaca);
        panelCampos.add(new JLabel("Modelo:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtModelo);
        panelCampos.add(new JLabel("Marca:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtMarca);
        panelCampos.add(new JLabel("Ano:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtAno);
        panelCampos.add(new JLabel("Preço (R$):") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtPreco);
        panelCampos.add(new JLabel("Cor:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
        panelCampos.add(txtCor);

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


        btnSalvar.addActionListener(e -> {
            try {
                int ano = Integer.parseInt(txtAno.getText());
                double preco = Double.parseDouble(txtPreco.getText().replace(",", "."));

                veiculoController.cadastrar(
                        txtPlaca.getText(),
                        txtModelo.getText(),
                        txtMarca.getText(),
                        ano,
                        preco,
                        txtCor.getText()
                );

                JOptionPane.showMessageDialog(addFrame, "Veículo cadastrado com sucesso!");
                addFrame.dispose();
            } catch (NumberFormatException nf) {
                JOptionPane.showMessageDialog(addFrame, "Erro: Ano e Preço devem ser números válidos.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(addFrame, "Erro ao salvar: " + ex.getMessage());
            }
        });

        btnCancelar.addActionListener(e -> addFrame.dispose());
        addFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        addFrame.setVisible(true);
    }

    // LISTAR VEÍCULOS
    private void listarVeiculos() {
        try {
            Set<Veiculo> lista = veiculoController.listarTodos();
            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 14));

            if (lista.isEmpty()) {
                area.setText("\n  Nenhum veículo cadastrado no sistema.");
            } else {
                for (Veiculo v : lista) {
                    String status = v.isDisponivel() ? "[DISPONÍVEL]" : "[VENDIDO]";
                    area.append(String.format(" %s %s %s (%d)\n", status, v.getMarca(), v.getModelo(), v.getAno()));
                    area.append(String.format(" PLACA: %s | COR: %s | PREÇO: R$ %.2f\n", v.getPlaca(), v.getCor(), v.getPreco()));
                    area.append(" ------------------------------------------------------------\n");
                }
            }

            JFrame frameLista = new JFrame("Relatório de Frota");
            frameLista.setExtendedState(JFrame.MAXIMIZED_BOTH);
            frameLista.add(new JScrollPane(area));
            frameLista.setLocationRelativeTo(null);
            frameLista.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao listar: " + ex.getMessage());
        }
    }
    private void buscarVeiculo() {
        String placa = JOptionPane.showInputDialog("Digite a Placa do veículo:");
        if (placa != null && !placa.isEmpty()) {
            try {
                Veiculo v = veiculoController.buscarPorPlaca(placa);
                if (v != null) {
                    String status = v.isDisponivel() ? "DISPONÍVEL PARA VENDA" : "JÁ VENDIDO";
                    String msg = String.format(
                            "Detalhes do Veículo:\n\nMarca/Modelo: %s %s\nAno: %d\nCor: %s\nPreço: R$ %.2f\n\nSTATUS: %s",
                            v.getMarca(), v.getModelo(), v.getAno(), v.getCor(), v.getPreco(), status
                    );
                    JOptionPane.showMessageDialog(null, msg);
                } else {
                    JOptionPane.showMessageDialog(null, "Nenhum veículo encontrado com a placa " + placa);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro na busca: " + ex.getMessage());
            }
        }
    }

    // MÉTODO ATUALIZAR VEÍCULO (padronizado)
    private void atualizarVeiculo() {
        String placa = JOptionPane.showInputDialog("Digite a Placa do veículo para editar:");
        if (placa == null || placa.isEmpty()) return;

        try {
            Veiculo v = veiculoController.buscarPorPlaca(placa);
            if (v == null) {
                JOptionPane.showMessageDialog(null, "Veículo não encontrado.");
                return;
            }

            JFrame editFrame = new JFrame("Editar Veículo");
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
                    "Editar Informações do Veículo",
                    TitledBorder.CENTER,
                    TitledBorder.TOP,
                    new Font("Arial", Font.BOLD, 14),
                    new Color(0, 70, 140)
            ));

            // Campos
            JTextField txtPlacaFixo = new JTextField(v.getPlaca());
            txtPlacaFixo.setEditable(false);
            txtPlacaFixo.setBackground(Color.LIGHT_GRAY);

            JTextField txtModelo = new JTextField(v.getModelo());
            JTextField txtMarca = new JTextField(v.getMarca());
            JTextField txtAno = new JTextField(String.valueOf(v.getAno()));
            JTextField txtPreco = new JTextField(String.valueOf(v.getPreco()));
            JTextField txtCor = new JTextField(v.getCor());
            System.out.println(txtPreco.getText());
            System.out.println(txtCor.getText());

            // Configurar campos para serem MENORES
            Dimension tamanhoCampo = new Dimension(180, 25);
            txtPlacaFixo.setPreferredSize(tamanhoCampo);
            txtModelo.setPreferredSize(tamanhoCampo);
            txtMarca.setPreferredSize(tamanhoCampo);
            txtAno.setPreferredSize(tamanhoCampo);
            txtPreco.setPreferredSize(tamanhoCampo);
            txtCor.setPreferredSize(tamanhoCampo);

            // Fontes menores
            Font fonteCampo = new Font("Arial", Font.PLAIN, 12);
            txtPlacaFixo.setFont(fonteCampo);
            txtModelo.setFont(fonteCampo);
            txtMarca.setFont(fonteCampo);
            txtAno.setFont(fonteCampo);
            txtPreco.setFont(fonteCampo);
            txtCor.setFont(fonteCampo);

            // Labels menores
            Font fonteLabel = new Font("Arial", Font.PLAIN, 12);

            // Adicionar ao painel
            panelCampos.add(new JLabel("Placa (somente leitura):") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtPlacaFixo);
            panelCampos.add(new JLabel("Modelo:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtModelo);
            panelCampos.add(new JLabel("Marca:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtMarca);
            panelCampos.add(new JLabel("Ano:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtAno);
            panelCampos.add(new JLabel("Preço:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtPreco);
            panelCampos.add(new JLabel("Cor:") {{ setFont(fonteLabel); setHorizontalAlignment(SwingConstants.RIGHT); }});
            panelCampos.add(txtCor);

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
                    v.setModelo(txtModelo.getText());
                    v.setMarca(txtMarca.getText());
                    v.setAno(Integer.parseInt(txtAno.getText()));
                    v.setPreco(Double.parseDouble(txtPreco.getText().replace(",", ".")));
                    v.setCor(txtCor.getText());

                    System.out.println(v);
                    veiculoController.atualizar(v);
                    JOptionPane.showMessageDialog(editFrame, "Dados atualizados com sucesso!");
                    editFrame.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(editFrame, "Erro ao atualizar: " + ex.getMessage());
                }
            });

            btnCancelar.addActionListener(e -> editFrame.dispose());
            editFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            editFrame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

    // MÉTODO ALTERAR STATUS (mantido intacto)
    private void alterarStatusVeiculo() {
        String placa = JOptionPane.showInputDialog("Digite a Placa do veículo para mudar o status:");
        if (placa != null && !placa.isEmpty()) {
            try {
                Veiculo v = veiculoController.buscarPorPlaca(placa);
                if (v == null) {
                    JOptionPane.showMessageDialog(null, "Veículo não encontrado.");
                    return;
                }

                String statusAtual = v.isDisponivel() ? "DISPONÍVEL" : "VENDIDO";
                String novoStatus = v.isDisponivel() ? "VENDIDO" : "DISPONÍVEL";

                int confirm = JOptionPane.showConfirmDialog(null,
                        "O veículo " + v.getModelo() + " está atualmente: " + statusAtual +
                                "\nDeseja alterar para: " + novoStatus + "?",
                        "Confirmar Alteração de Status", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    String mensagem = veiculoController.trocarStatus(placa);
                    JOptionPane.showMessageDialog(null, mensagem);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
            }
        }
    }

    // MÉTODO REMOVER VEÍCULO (mantido intacto)
    private void removerVeiculo() {
        String placa = JOptionPane.showInputDialog("Digite a Placa para EXCLUIR:");
        if (placa != null && !placa.isEmpty()) {
            int confirm = JOptionPane.showConfirmDialog(null,
                    "Tem certeza que deseja apagar o veículo de placa " + placa + "?\nEssa ação não pode ser desfeita.",
                    "Atenção", JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    veiculoController.deletar(placa);
                    JOptionPane.showMessageDialog(null, "Veículo removido da frota.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Erro ao deletar: " + ex.getMessage());
                }
            }
        }
    }
}