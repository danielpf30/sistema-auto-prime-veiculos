package controller;

import model.Cliente;
import service.ClienteService;
import java.util.Set;

public class ClienteController {

    private ClienteService service;

    public ClienteController() {
        this.service = new ClienteService();
    }

    public void cadastrar(String cpf, String nome, String telefone, String email) throws Exception {
        // 1. Cria o objeto (Se tiver validação no Construtor/Set, estoura aqui)
        Cliente novoCliente = new Cliente(cpf, nome, telefone, email);
        service.salvar(novoCliente);
    }

    public Cliente buscarPorCpf(String cpf) throws Exception {
        return service.buscarPorCpf(cpf);
    }

    public void atualizar(Cliente cliente) throws Exception {
        service.atualizar(cliente);
    }

    public Set<Cliente> listarTodos() throws Exception {
        return service.listartodos();
    }

    public void deletar(String cpf) throws Exception {
        service.deletar(cpf);
    }
}
