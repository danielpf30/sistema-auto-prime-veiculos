import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import model.Cliente;
import service.ClienteService;

public class InterfaceGrafica {

    private static ClienteService clienteService;

    static {
        try {
            clienteService = new ClienteService();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erro crítico ao iniciar banco de dados: " + e.getMessage());
            System.exit(1);
        }
    }

    public static void main(String[] args) {
        // Criar a janela principal
        JFrame frame = new JFrame("Sistema de Cadastro");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(700, 500);
        frame.setLayout(new BorderLayout());

        // Painel de Menu Principal
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(4, 1)); // 4 linhas, 1 coluna

        JButton btnAdicionarCliente = new JButton("Adicionar Cliente");
        JButton btnRemoverCliente = new JButton("Remover Cliente");
        JButton btnBuscarCliente = new JButton("Buscar Cliente");
        JButton btnAtualizarCliente = new JButton("Atualizar Cliente");
        JButton btnSair = new JButton("Sair");

        // Adicionar botões ao painel
        menuPanel.add(btnAdicionarCliente);
        menuPanel.add(btnRemoverCliente);
        menuPanel.add(btnBuscarCliente);
        menuPanel.add(btnAtualizarCliente);
        menuPanel.add(btnSair);

        // Adicionar o painel ao frame
        frame.add(menuPanel, BorderLayout.CENTER);

        // Exibir a janela
        frame.setVisible(true);

        // Ação de adicionar cliente
        btnAdicionarCliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                adicionarCliente();
            }
        });

        // Ação de remover cliente
        btnRemoverCliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                removerCliente();
            }
        });

        // Ação de buscar cliente
        btnBuscarCliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarCliente();
            }
        });

        btnAtualizarCliente.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                atualizarCliente();
            }
        });

        // Ação de sair
        btnSair.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0); // Fecha o aplicativo
            }
        });
    }

    // Método para Adicionar Cliente
    private static void adicionarCliente() {
        // Criar uma nova janela para adicionar cliente
        JFrame addFrame = new JFrame("Adicionar Cliente");
        addFrame.setSize(400, 300);
        addFrame.setLayout(new GridLayout(5, 2));

        // Campos de entrada
        JTextField cpfField = new JTextField();
        JTextField nomeField = new JTextField();
        JTextField telefoneField = new JTextField();
        JTextField emailField = new JTextField();

        // Botão de Salvar
        JButton saveButton = new JButton("Salvar");

        // Adicionar os componentes na janela
        addFrame.add(new JLabel("CPF:"));
        addFrame.add(cpfField);
        addFrame.add(new JLabel("Nome:"));
        addFrame.add(nomeField);
        addFrame.add(new JLabel("Telefone:"));
        addFrame.add(telefoneField);
        addFrame.add(new JLabel("Email:"));
        addFrame.add(emailField);
        addFrame.add(saveButton);

        // Ação de salvar cliente
        saveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cpf = cpfField.getText();
                String nome = nomeField.getText();
                String telefone = telefoneField.getText();
                String email = emailField.getText();

                Cliente cliente = new Cliente(cpf, nome, telefone, email);

                    try {
                        clienteService.salvar(cliente);
                        JOptionPane.showMessageDialog(addFrame, "Cliente salvo com sucesso!");
                        addFrame.dispose();
                    } catch (Exception ex) {
                        // Se falhar ao iniciar (banco corrompido, etc), avisa e fecha
                        JOptionPane.showMessageDialog(null, "Erro crítico ao iniciar banco de dados: " + ex.getMessage());

                    }

            }
        });

        // Exibir a janela
        addFrame.setVisible(true);
    }

    // Método para Atualizar Cliente
    private static void atualizarCliente() {
        // 1. Pede o CPF primeiro
        String cpf = JOptionPane.showInputDialog("Digite o CPF do cliente para editar:");
        if (cpf == null || cpf.trim().isEmpty()) return;

        try {
            Cliente cliente = clienteService.buscarPorCpf(cpf);
            if (cliente == null) {
                JOptionPane.showMessageDialog(null, "Cliente não encontrado!");
                return;
            }

            // 2. Cria a janela de edição (Preenchida com os dados do cliente)
            JFrame editFrame = new JFrame("Editar Cliente");
            editFrame.setSize(400, 300);
            editFrame.setLayout(new GridLayout(5, 2));

            JTextField cpfField = new JTextField(cliente.getCpf());
            cpfField.setEditable(false); // TRAVA O CPF (Não pode mudar ID)

            JTextField nomeField = new JTextField(cliente.getNome());
            JTextField telefoneField = new JTextField(cliente.getTelefone());
            JTextField emailField = new JTextField(cliente.getEmail());
            JButton updateButton = new JButton("Atualizar Dados");

            editFrame.add(new JLabel("CPF (Bloqueado):"));
            editFrame.add(cpfField);
            editFrame.add(new JLabel("Nome:"));
            editFrame.add(nomeField);
            editFrame.add(new JLabel("Telefone:"));
            editFrame.add(telefoneField);
            editFrame.add(new JLabel("Email:"));
            editFrame.add(emailField);
            editFrame.add(updateButton);

            // 3. Ação do botão Atualizar
            updateButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    // Atualiza o objeto com o que o usuário digitou
                    cliente.setNome(nomeField.getText());
                    cliente.setTelefone(telefoneField.getText());
                    cliente.setEmail(emailField.getText());

                    try {
                        clienteService.atualizar(cliente);
                        JOptionPane.showMessageDialog(editFrame, "Cliente atualizado com sucesso!");
                        editFrame.dispose();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(editFrame, ex.getMessage(), "Erro", JOptionPane.WARNING_MESSAGE);
                    }
                }
            });

            editFrame.setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null, "Erro ao buscar: " + ex.getMessage());
        }
    }

    // Método para Remover Cliente
    private static void removerCliente() {
        // Criar uma nova janela para remover cliente
        JFrame removeFrame = new JFrame("Remover Cliente");
        removeFrame.setSize(300, 200);
        removeFrame.setLayout(new FlowLayout());

        // Campo de entrada para CPF
        JTextField cpfField = new JTextField(15);
        JButton removeButton = new JButton("Remover");

        // Adicionar os componentes
        removeFrame.add(new JLabel("Digite o CPF do Cliente:"));
        removeFrame.add(cpfField);
        removeFrame.add(removeButton);

        // Ação de remover cliente
        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cpf = cpfField.getText();
                try {
                    clienteService.deletar(cpf);
                    JOptionPane.showMessageDialog(removeFrame, "Cliente removido com sucesso!");
                    removeFrame.dispose();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(removeFrame, ex.getMessage(), "Erro", JOptionPane.WARNING_MESSAGE);
                }
            }
        });

        removeFrame.setVisible(true);
    }

    // Método para Buscar Cliente
    private static void buscarCliente() {
        // Criar uma nova janela para buscar cliente
        JFrame searchFrame = new JFrame("Buscar Cliente");
        searchFrame.setSize(300, 200);
        searchFrame.setLayout(new FlowLayout());

        // Campo de entrada para CPF
        JTextField cpfField = new JTextField(15);
        JButton searchButton = new JButton("Buscar");

        // Adicionar os componentes
        searchFrame.add(new JLabel("Digite o CPF do Cliente:"));
        searchFrame.add(cpfField);
        searchFrame.add(searchButton);

        // Ação de buscar cliente
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String cpf = cpfField.getText();
                Cliente cliente = null;
                try {
                     cliente = clienteService.buscarPorCpf(cpf);

                    if (cliente != null) {
                        JOptionPane.showMessageDialog(searchFrame, "Encontrado:\n" + cliente);
                    } else {
                        JOptionPane.showMessageDialog(searchFrame, "Cliente não encontrado.");
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(searchFrame, ex.getMessage());
                }
            }
        });
        // Exibir a janela
        searchFrame.setVisible(true);
    }
}
