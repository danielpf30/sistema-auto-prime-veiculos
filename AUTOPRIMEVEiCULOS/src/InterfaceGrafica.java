import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import dao.ClienteDAO;
import model.Cliente;

public class InterfaceGrafica {

    private static ClienteDAO clienteDao;

    // Inicializa o DAO
    static {
        try {
            clienteDao = new ClienteDAO();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {
        // Criar a janela principal
        JFrame frame = new JFrame("Sistema de Cadastro");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 400);
        frame.setLayout(new BorderLayout());

        // Painel de Menu Principal
        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(4, 1)); // 4 linhas, 1 coluna

        JButton btnAdicionarCliente = new JButton("Adicionar Cliente");
        JButton btnRemoverCliente = new JButton("Remover Cliente");
        JButton btnBuscarCliente = new JButton("Buscar Cliente");
        JButton btnSair = new JButton("Sair");

        // Adicionar botões ao painel
        menuPanel.add(btnAdicionarCliente);
        menuPanel.add(btnRemoverCliente);
        menuPanel.add(btnBuscarCliente);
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
                    if (clienteDao.salvar(cliente)) {
                        JOptionPane.showMessageDialog(addFrame, "Cliente salvo com sucesso!");
                    } else {
                        JOptionPane.showMessageDialog(addFrame, "Erro ao salvar cliente!");
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }

                // Fechar a janela de adicionar cliente
                addFrame.dispose();
            }
        });

        // Exibir a janela
        addFrame.setVisible(true);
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
                    if (clienteDao.deletarPorCpf(cpf)) {
                        JOptionPane.showMessageDialog(removeFrame, "Cliente removido com sucesso!");
                    } else {
                        JOptionPane.showMessageDialog(removeFrame, "Cliente não encontrado!");
                    }
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
                removeFrame.dispose();
            }
        });

        // Exibir a janela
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
                    cliente = clienteDao.buscarPorCpf(cpf);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                } catch (ClassNotFoundException ex) {
                    throw new RuntimeException(ex);
                }
                if (cliente != null) {
                    JOptionPane.showMessageDialog(searchFrame, "Cliente encontrado: " + cliente);
                } else {
                    JOptionPane.showMessageDialog(searchFrame, "Cliente não encontrado!");
                }
                searchFrame.dispose();
            }
        });

        // Exibir a janela
        searchFrame.setVisible(true);
    }
}
