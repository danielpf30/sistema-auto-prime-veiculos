package view;

import controller.VeiculoController;
import controller.FuncionarioController;
import model.Veiculo;
import model.Funcionario;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.Set;

public class MenuVeiculo extends JFrame {

    private VeiculoController veiculoController;
    private FuncionarioController authController; // Controlador de segurança

    public MenuVeiculo() {
        super("Gestão de Veículos - AUTO PRIME LTDA");

        try {
            veiculoController = new VeiculoController();
            authController = new FuncionarioController();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro crítico ao iniciar controllers: " + e.getMessage());
            dispose();
            return;
        }

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        // --- LAYOUT PRINCIPAL ---
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.setBorder(new EmptyBorder(20, 40, 20, 40));

        // Títulos
        JLabel titulo = new JLabel("GESTÃO DE VEÍCULOS", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 24));
        titulo.setForeground(new Color(0, 70, 140)); // Azul Institucional
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitulo = new JLabel("FROTA E ESTOQUE", SwingConstants.CENTER);
        subtitulo.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitulo.setForeground(new Color(102, 102, 102));
        subtitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        panelCentral.add(titulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 10)));
        panelCentral.add(subtitulo);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 40)));

        // --- BOTÕES ---

        // Ações Públicas (Consulta)
        JButton btnListar = criarBotaoAzul("Ver Todos os Veículos");
        JButton btnBuscar = criarBotaoAzul("Buscar por Placa");

        // Ações Administrativas (Restritas 🔒)
        JButton btnAdicionar = criarBotaoEscuro("Cadastrar Novo Veículo 🔒");
        JButton btnAtualizar = criarBotaoEscuro("Editar Veículo 🔒");

        // --- NOVO BOTÃO DE STATUS ---
        JButton btnStatus = criarBotaoLaranja("Alterar Status (Venda/Devolução) 🔄");

        JButton btnRemover = criarBotaoEscuro("Remover da Frota 🔒");

        JButton btnSair = criarBotaoVermelho("Fechar Janela");

        // Adicionando ao painel com espaçamento
        panelCentral.add(btnListar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnBuscar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));

        panelCentral.add(new JLabel("Área Restrita (Funcionários):") {{ setAlignmentX(Component.CENTER_ALIGNMENT); }});
        panelCentral.add(Box.createRigidArea(new Dimension(0, 5)));

        panelCentral.add(btnAdicionar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));
        panelCentral.add(btnAtualizar);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));

        // Adicionando o botão de status no painel
        panelCentral.add(btnStatus);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 15)));

        panelCentral.add(btnRemover);
        panelCentral.add(Box.createRigidArea(new Dimension(0, 30)));
        panelCentral.add(btnSair);

        gbc.gridx = 0; gbc.gridy = 0;
        gbc.weightx = 1.0; gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.CENTER;
        add(panelCentral, gbc);

        // --- EVENTOS (AÇÕES) ---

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

        // Ação do botão de status (Também protegido)
        btnStatus.addActionListener(e -> {
            if (validarAcessoFuncionario()) alterarStatusVeiculo();
        });

        btnRemover.addActionListener(e -> {
            if (validarAcessoFuncionario()) removerVeiculo();
        });
    }

    // --- MÉTODOS VISUAIS (DESIGN) ---

    private JButton criarBotaoAzul(String texto) {
        JButton botao = new JButton(texto);
        estilizarBotao(botao, new Color(0, 100, 200));
        return botao;
    }

    private JButton criarBotaoEscuro(String texto) {
        JButton botao = new JButton(texto);
        estilizarBotao(botao, new Color(60, 60, 80)); // Cinza escuro para indicar restrição
        return botao;
    }

    // Novo estilo para o botão de status
    private JButton criarBotaoLaranja(String texto) {
        JButton botao = new JButton(texto);
        estilizarBotao(botao, new Color(255, 140, 0)); // Laranja
        return botao;
    }

    private JButton criarBotaoVermelho(String texto) {
        JButton botao = new JButton(texto);
        estilizarBotao(botao, new Color(200, 50, 50));
        return botao;
    }

    private void estilizarBotao(JButton botao, Color cor) {
        botao.setFont(new Font("Arial", Font.PLAIN, 14));
        botao.setBackground(cor);
        botao.setForeground(Color.WHITE);
        botao.setFocusPainted(false);
        botao.setMaximumSize(new Dimension(280, 45));
        botao.setAlignmentX(Component.CENTER_ALIGNMENT);
        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    // --- SEGURANÇA / LOGIN 🔒 ---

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
                // Chama o controller de funcionário para validar
                Funcionario f = authController.autenticar(txtEmail.getText(), new String(txtSenha.getPassword()));
                if (f != null) {
                    return true; // Liberado
                } else {
                    JOptionPane.showMessageDialog(null, "Acesso Negado! Credenciais inválidas.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro na validação: " + ex.getMessage());
            }
        }
        return false; // Bloqueado
    }

    // --- LÓGICA DO SISTEMA ---

    // MÉTODO NOVO: Alterar Status
    private void alterarStatusVeiculo() {
        String placa = JOptionPane.showInputDialog("Digite a Placa do veículo para mudar o status:");
        if (placa != null && !placa.isEmpty()) {
            try {
                // Busca primeiro para mostrar como está agora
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
                    // Chama o controller para inverter
                    String mensagem = veiculoController.trocarStatus(placa);
                    JOptionPane.showMessageDialog(null, mensagem);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
            }
        }
    }

    private void adicionarVeiculo() {
        JFrame frame = new JFrame("Novo Veículo");
        frame.setSize(500, 500);
        frame.setLayout(new BorderLayout());
        frame.setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(6, 2, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField txtPlaca = new JTextField();
        JTextField txtModelo = new JTextField();
        JTextField txtMarca = new JTextField();
        JTextField txtAno = new JTextField();
        JTextField txtPreco = new JTextField();
        JTextField txtCor = new JTextField(); // Novo Campo Cor

        p.add(new JLabel("Placa:")); p.add(txtPlaca);
        p.add(new JLabel("Modelo:")); p.add(txtModelo);
        p.add(new JLabel("Marca:")); p.add(txtMarca);
        p.add(new JLabel("Ano (Ex: 2025):")); p.add(txtAno);
        p.add(new JLabel("Preço (R$):")); p.add(txtPreco);
        p.add(new JLabel("Cor:")); p.add(txtCor);

        JButton btnSalvar = new JButton("Salvar Veículo");
        btnSalvar.setBackground(new Color(0, 100, 200));
        btnSalvar.setForeground(Color.WHITE);

        frame.add(p, BorderLayout.CENTER);
        frame.add(btnSalvar, BorderLayout.SOUTH);

        btnSalvar.addActionListener(e -> {
            try {
                // Conversão de tipos
                int ano = Integer.parseInt(txtAno.getText());
                double preco = Double.parseDouble(txtPreco.getText().replace(",", "."));

                // CHAMA O SEU CONTROLLER (MÉTODO CADASTRAR)
                veiculoController.cadastrar(
                        txtPlaca.getText(),
                        txtModelo.getText(),
                        txtMarca.getText(),
                        ano,
                        preco,
                        txtCor.getText()
                );

                JOptionPane.showMessageDialog(frame, "Veículo cadastrado com sucesso!");
                frame.dispose();
            } catch (NumberFormatException nf) {
                JOptionPane.showMessageDialog(frame, "Erro: Ano e Preço devem ser números válidos.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Erro ao salvar: " + ex.getMessage());
            }
        });
        frame.setVisible(true);
    }

    private void listarVeiculos() {
        try {
            // Usa listarTodos para o Gerente ver tudo
            Set<Veiculo> lista = veiculoController.listarTodos();

            JTextArea area = new JTextArea();
            area.setEditable(false);
            area.setFont(new Font("Monospaced", Font.PLAIN, 14));

            if (lista.isEmpty()) {
                area.setText("\n  Nenhum veículo cadastrado no sistema.");
            } else {
                for (Veiculo v : lista) {
                    // Formata a exibição
                    String status = v.isDisponivel() ? "[DISPONÍVEL]" : "[VENDIDO]";
                    area.append(String.format(" %s %s %s (%d)\n", status, v.getMarca(), v.getModelo(), v.getAno()));
                    area.append(String.format(" PLACA: %s | COR: %s | PREÇO: R$ %.2f\n", v.getPlaca(), v.getCor(), v.getPreco()));
                    area.append(" ------------------------------------------------------------\n");
                }
            }

            JFrame frameLista = new JFrame("Relatório de Frota");
            frameLista.setSize(600, 600);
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

    private void atualizarVeiculo() {
        String placa = JOptionPane.showInputDialog("Digite a Placa do veículo para editar:");
        if (placa == null || placa.isEmpty()) return;

        try {
            // Primeiro busca para garantir que existe
            Veiculo v = veiculoController.buscarPorPlaca(placa);
            if (v == null) {
                JOptionPane.showMessageDialog(null, "Veículo não encontrado.");
                return;
            }

            JFrame frameEdit = new JFrame("Editar: " + v.getModelo());
            frameEdit.setSize(500, 500);
            frameEdit.setLayout(new BorderLayout());
            frameEdit.setLocationRelativeTo(null);

            JPanel p = new JPanel(new GridLayout(6, 2, 10, 10));
            p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

            // Preenche os campos com os dados atuais
            JTextField txtModelo = new JTextField(v.getModelo());
            JTextField txtMarca = new JTextField(v.getMarca());
            JTextField txtAno = new JTextField(String.valueOf(v.getAno()));
            JTextField txtPreco = new JTextField(String.valueOf(v.getPreco()));
            JTextField txtCor = new JTextField(v.getCor());

            p.add(new JLabel("Placa (Fixa):"));
            JTextField txtPlacaFixo = new JTextField(v.getPlaca());
            txtPlacaFixo.setEditable(false); // Não deixa mudar placa
            p.add(txtPlacaFixo);

            p.add(new JLabel("Modelo:")); p.add(txtModelo);
            p.add(new JLabel("Marca:")); p.add(txtMarca);
            p.add(new JLabel("Ano:")); p.add(txtAno);
            p.add(new JLabel("Preço:")); p.add(txtPreco);
            p.add(new JLabel("Cor:")); p.add(txtCor);

            JButton btnAtt = new JButton("Confirmar Alterações");
            btnAtt.setBackground(new Color(0, 100, 200));
            btnAtt.setForeground(Color.WHITE);

            frameEdit.add(p, BorderLayout.CENTER);
            frameEdit.add(btnAtt, BorderLayout.SOUTH);

            btnAtt.addActionListener(e -> {
                try {
                    // Atualiza o objeto Veiculo
                    v.setModelo(txtModelo.getText());
                    v.setMarca(txtMarca.getText());
                    v.setAno(Integer.parseInt(txtAno.getText()));
                    v.setPreco(Double.parseDouble(txtPreco.getText().replace(",", ".")));
                    v.setCor(txtCor.getText());

                    // Manda o objeto atualizado para o Controller
                    veiculoController.atualizar(v);

                    JOptionPane.showMessageDialog(frameEdit, "Dados atualizados com sucesso!");
                    frameEdit.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frameEdit, "Erro ao atualizar: " + ex.getMessage());
                }
            });
            frameEdit.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro: " + ex.getMessage());
        }
    }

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