package service;

import dao.FuncionarioDAO;
import model.Funcionario;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class FuncionarioService {

    private FuncionarioDAO dao;

    // Tabela de Cargos e Salários (Simulando um banco de dados de RH)
    private static final Map<String, Double> TABELA_CARGOS = new HashMap<>();

    public FuncionarioService() {
        try {
            this.dao = new FuncionarioDAO();
            inicializarCargos(); // Preenche a tabela quando o serviço começa
        } catch (Exception e) {
            throw new RuntimeException("Erro ao conectar com o banco de funcionários.");
        }
    }

    private void inicializarCargos() {
        TABELA_CARGOS.put("GERENTE", 5500.00);
        TABELA_CARGOS.put("VENDEDOR", 2200.00 + 500.00); // Salário + Comissão fixa estimada
        TABELA_CARGOS.put("ATENDENTE", 1800.00);
        TABELA_CARGOS.put("MECANICO", 3000.00);
        TABELA_CARGOS.put("ESTAGIARIO", 1200.00);
    }

    // Método público para a Tela (View) preencher o JComboBox (Menu suspenso)
    // vai garantir que o usuario nao digite errado, ele vai escolher o cargo pelas opçoes q aparecer
    public String[] getListaCargos() {
        return TABELA_CARGOS.keySet().toArray(new String[0]);
    }

    public void cadastrar(String cpf, String nome, String cargo, String telefone, String email, String senha) throws Exception {

        // Descobri o salário base no cargo escolhido
        if (cargo == null || !TABELA_CARGOS.containsKey(cargo.toUpperCase())) {
            throw new Exception("Cargo inválido! Escolha um cargo da lista.");
        }

        double salarioCalculado = TABELA_CARGOS.get(cargo.toUpperCase());
        // O construtor pede: CPF, Nome, Cargo, Telefone, Email, Senha, Salario
        Funcionario novoFuncionario = new Funcionario(
                cpf,
                nome,
                cargo.toUpperCase(),
                telefone,
                email,
                senha,
                salarioCalculado // Passamos o valor que o foi calculado acima
        );

        if (dao.buscarPorCpf(novoFuncionario.getCpf()) != null) {
            throw new Exception("Erro: Já existe um funcionário com este CPF.");
        }
        dao.salvar(novoFuncionario);
    }

    public Set<Funcionario> listarTodos() throws Exception {
        return dao.getObjetos();
    }

    public Funcionario buscarPorCpf(String cpf) throws Exception {
        return dao.buscarPorCpf(cpf);
    }

    public void atualizar(Funcionario funcionario) throws Exception {
        if (dao.buscarPorCpf(funcionario.getCpf()) == null) {
            throw new Exception("Erro: Funcionário não encontrado para atualização.");
        }

        String cargoAtual = funcionario.getCargo().toUpperCase();

        if (TABELA_CARGOS.containsKey(cargoAtual)) {
            double novoSalario = TABELA_CARGOS.get(cargoAtual);
            funcionario.setSalario(novoSalario);
        } else {
            throw new Exception("Erro: Cargo inválido na atualização.");
        }
        dao.atualizar(funcionario);
    }

    public void deletar(String cpf) throws Exception {
        dao.deletarPorCpf(cpf);
    }

    public Funcionario autenticar(String email, String senha) throws Exception {
        for (Funcionario f : dao.getObjetos()) {
            if (f.getEmail().equalsIgnoreCase(email) && f.getSenha().equals(senha)) {
                return f;
            }
        }
        return null;
    }
}
