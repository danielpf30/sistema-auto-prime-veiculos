import dao.ClienteDAO;
import dao.FuncionarioDAO;
import dao.VeiculoDAO;
import dao.VendaDAO;
import model.Cliente;
import model.Funcionario;
import model.Veiculo;
import model.Venda;


public class Main{
    public static void main(String[] args) {
        try {
            System.out.println("=== INICIANDO BATERIA DE TESTES GERAL ===");

            // --- 1. TESTE FUNCIONÁRIO ---
            System.out.println("\n>> [1/4] Testando FUNCIONÁRIO...");
            FuncionarioDAO funcDao = new FuncionarioDAO();
            // Ordem: CPF, Nome, Matrícula, Cargo, Email, Telefone, Senha
            Funcionario f1 = new Funcionario("999.999.999-99", "Carlos Vendedor", "MAT-001", "Vendedor", "carlos@loja.com", "9999-1234", "senha123");

            if (funcDao.salvar(f1)) System.out.println("Sucesso: Funcionário salvo.");
            else System.out.println("Aviso: Funcionário já existia.");

            // --- 2. TESTE VEÍCULO ---
            System.out.println("\n>> [2/4] Testando VEÍCULO...");
            VeiculoDAO veiculoDao = new VeiculoDAO();
            // Ordem: Marca, Modelo, Placa, Ano
            Veiculo v1 = new Veiculo("Honda", "Civic", 2020, "ABC-1234");

            if (veiculoDao.salvar(v1)) System.out.println("Sucesso: Veículo salvo.");
            else System.out.println("Aviso: Veículo já existia.");

            // --- 3. TESTE CLIENTE (Necessário para a venda) ---
            System.out.println("\n>> [3/4] Testando CLIENTE...");
            ClienteDAO clienteDao = new ClienteDAO();
            Cliente c1 = new Cliente("111.111.111-11", "Cliente Teste", "8888-8888", "cliente@teste.com");
            clienteDao.salvar(c1);
            System.out.println("Sucesso: Cliente garantido.");

            // --- 4. TESTE VENDA (A Prova de Fogo) ---
            System.out.println("\n>> [4/4] Testando VENDA (Integração)...");
            VendaDAO vendaDao = new VendaDAO();

            // Criando uma venda usando os objetos criados acima
            // Ordem: Veiculo, Funcionario, Cliente, ValorFinal
            Venda venda = new Venda(55000.00,v1,f1,c1);

            if (vendaDao.salvar(venda)) {
                System.out.println("Sucesso: Venda registrada!");
                System.out.println("ID da Venda Gerado: " + venda.getId());
                System.out.println("Data da Venda: " + venda.getDataVenda());
            } else {
                System.out.println("Erro ao salvar venda.");
            }


        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ FALHA CRÍTICA: " + e.getMessage());
        }
    }

}