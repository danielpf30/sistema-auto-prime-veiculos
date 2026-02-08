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

    // --- MÉTODO PRINCIPAL: REALIZAR A VENDA ---
    public void registrarVenda(String placa, String cpfCliente, String cpfVendedor, double valorNegociado) throws Exception {

        // 1. BUSCAR E VALIDAR O VEÍCULO 🚗
        if (placa == null || placa.isEmpty()) throw new Exception("A placa do veículo é obrigatória.");

        Veiculo veiculo = veiculoDAO.buscarPorPlaca(placa);
        if (veiculo == null) {
            throw new Exception("Veículo não encontrado no estoque.");
        }

        // Regra de Ouro: Só vende se estiver disponível!
        if (!veiculo.isDisponivel()) {
            throw new Exception("ERRO CRÍTICO: Este veículo já consta como VENDIDO.");
        }

        // 2. BUSCAR E VALIDAR O CLIENTE 👤
        if (cpfCliente == null || cpfCliente.isEmpty()) throw new Exception("O CPF do cliente é obrigatório.");

        Cliente cliente = clienteDAO.buscarPorCpf(cpfCliente);
        if (cliente == null) {
            throw new Exception("Cliente não cadastrado. Cadastre o cliente antes de vender.");
        }

        // 3. BUSCAR E VALIDAR O VENDEDOR 💼
        if (cpfVendedor == null || cpfVendedor.isEmpty()) throw new Exception("O CPF do vendedor é obrigatório.");

        Funcionario vendedor = funcionarioDAO.buscarPorCpf(cpfVendedor);
        if (vendedor == null) {
            throw new Exception("Vendedor não encontrado.");
        }

        // 4. CRIAR O OBJETO VENDA 📝
        // O construtor pede: (valor, data, veiculo, funcionario, cliente)
        // Nota: Passamos LocalDateTime.now() apenas para preencher o argumento,
        // pois sua classe Venda já gera a data atual internamente.
        Venda novaVenda = new Venda(
                valorNegociado,
                LocalDateTime.now(),
                veiculo,
                vendedor,
                cliente
        );

        // 5. SALVAR NO BANCO
        vendaDAO.salvar(novaVenda);

        // 6. ATUALIZAR O ESTOQUE (BAIXA NO VEÍCULO) 📉
        // Isso é crucial: O carro deixa de estar disponível imediatamente.
        veiculo.setDisponivel(false);
        veiculoDAO.atualizar(veiculo);
    }

    // --- LISTAGEM E RELATÓRIOS ---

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
