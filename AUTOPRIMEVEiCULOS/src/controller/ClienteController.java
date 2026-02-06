package controller;

import model.Cliente;
import service.ClienteService;

public class ClienteController {

    private ClienteService service;

    public ClienteController() {
        // O Controller inicializa o Service (quem resolve o problema)
        this.service = new ClienteService();
    }

    // A View vai mandar apenas Strings. O Controller transforma em Objeto.
    public void cadastrar(String cpf, String nome, String telefone, String email) throws Exception {
        // 1. Cria o objeto (Se tiver validação no Construtor/Set, estoura aqui)
        Cliente novoCliente = new Cliente(cpf, nome, telefone, email);
        service.salvar(novoCliente);
    }

    // Para atualizar, a View manda o objeto já modificado, o Controller repassa
    public void atualizar(Cliente cliente) throws Exception {
        service.atualizar(cliente);
    }

    // Apenas repassa o pedido de exclusão
    public void deletar(String cpf) throws Exception {
        service.deletar(cpf);
    }

    // O Controller busca e entrega o objeto para a View mostrar na tela
    public Cliente buscarPorCpf(String cpf) throws Exception {
        return service.buscarPorCpf(cpf);
    }
}
