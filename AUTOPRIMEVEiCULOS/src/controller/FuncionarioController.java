package controller;

import model.Funcionario;
import service.FuncionarioService;
import java.util.Set;

public class FuncionarioController {

    private FuncionarioService service;

    public FuncionarioController() {
        this.service = new FuncionarioService();
    }

    // Método que a Tela chama quando clica em "Salvar"
    public void cadastrar(String cpf, String nome, String cargo, String telefone, String email, String senha) throws Exception {
        service.cadastrar(cpf, nome, cargo, telefone, email, senha);
    }

    // Método que a Tela chama quando clica em "Atualizar"
    public void atualizar(Funcionario funcionario) throws Exception {
        service.atualizar(funcionario);
    }

    public void deletar(String cpf) throws Exception {
        service.deletar(cpf);
    }

    public Funcionario buscarPorCpf(String cpf) throws Exception {
        return service.buscarPorCpf(cpf);
    }

    public Set<Funcionario> listarTodos() throws Exception {
        return service.listarTodos();
    }

    // A View vai chamar isso para preencher o JComboBox (Menu de Opções)
    public String[] getListaCargos() {
        return service.getListaCargos();
    }

    // Método para a Tela de Login
    public Funcionario autenticar(String email, String senha) throws Exception {
        return service.autenticar(email, senha);
    }
}
