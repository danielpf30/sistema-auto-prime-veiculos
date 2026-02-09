package service;

import dao.ClienteDAO;
import dao.FuncionarioDAO;
import dao.VeiculoDAO;
import dao.VendaDAO;
import model.Cliente;
import model.Funcionario;
import model.Veiculo;
import model.Venda;

import java.time.LocalDateTime;
import java.util.Set;

public class VendaService {

    private VendaDAO vendaDAO;
    private VeiculoDAO veiculoDAO;
    private ClienteDAO clienteDAO;
    private FuncionarioDAO funcionarioDAO;

    public VendaService() {
        try {
            this.vendaDAO = new VendaDAO();
            this.veiculoDAO = new VeiculoDAO();
            this.clienteDAO = new ClienteDAO();
            this.funcionarioDAO = new FuncionarioDAO();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao conectar com os bancos de dados: " + e.getMessage());
        }
    }

    public void registrarVenda(String placa, String cpfCliente, String cpfVendedor, double valorNegociado) throws Exception {

        if (placa == null || placa.isEmpty()) throw new Exception("A placa do veículo é obrigatória.");

        Veiculo veiculo = veiculoDAO.buscarPorPlaca(placa);
        if (veiculo == null) {
            throw new Exception("Veículo não encontrado no estoque.");
        }

        // Só vende se estiver disponível!
        if (!veiculo.isDisponivel()) {
            throw new Exception("ERRO CRÍTICO: Este veículo já consta como VENDIDO.");
        }

        if (cpfCliente == null || cpfCliente.isEmpty()) throw new Exception("O CPF do cliente é obrigatório.");

        Cliente cliente = clienteDAO.buscarPorCpf(cpfCliente);
        if (cliente == null) {
            throw new Exception("Cliente não cadastrado. Cadastre o cliente antes de vender.");
        }

        if (cpfVendedor == null || cpfVendedor.isEmpty()) throw new Exception("O CPF do vendedor é obrigatório.");

        Funcionario vendedor = funcionarioDAO.buscarPorCpf(cpfVendedor);
        if (vendedor == null) {
            throw new Exception("Vendedor não encontrado.");
        }

        // Passamos LocalDateTime.now() apenas para preencher o argumento,
        // pois sua classe Venda já gera a data atual internamente.
        Venda novaVenda = new Venda(
                valorNegociado,
                LocalDateTime.now(),
                veiculo,
                vendedor,
                cliente
        );

        vendaDAO.salvar(novaVenda);

        veiculo.setDisponivel(false);
        veiculoDAO.atualizar(veiculo);
    }

    public Set<Venda> listarVendas() throws Exception {
        return vendaDAO.getObjetos();
    }

    // Método extra para buscar uma venda específica pelo ID (UUID)
    // Pode ser útil para gerar recibo depois
    public Venda buscarVendaPorId(String id) throws Exception {
        for (Venda v : vendaDAO.getObjetos()) {
            if (v.getId().equals(id)) {
                return v;
            }
        }
        return null;
    }
}
