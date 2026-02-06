package dao;

import model.Cliente;

import java.io.IOException;
import java.util.Set;

public class ClienteDAO extends GenericDAO<Cliente> {

    public ClienteDAO() throws IOException {
        super("clientes.bin");
    }

    // Método para buscar cliente por CPF
    public Cliente buscarPorCpf(String cpf) throws IOException, ClassNotFoundException {
        Set<Cliente> clientes = getObjetos();
        for (Cliente cliente : clientes) {
            if (cliente.getCpf().equals(cpf)) {
                return cliente;
            }
        }
        return null; // Retorna null se o cliente não for encontrado
    }

    // Método para buscar cliente por email
    public Cliente buscarPorEmail(String email) throws IOException, ClassNotFoundException {
        Set<Cliente> clientes = getObjetos();
        for (Cliente cliente : clientes) {
            if (cliente.getEmail().equals(email)) {
                return cliente;
            }
        }
        return null; // Retorna null se o cliente não for encontrado
    }

    // Método para deletar cliente por CPF
    public boolean deletarPorCpf(String cpf) throws IOException, ClassNotFoundException {
        Cliente clienteEncontrado = buscarPorCpf(cpf);
        if (clienteEncontrado != null) {
            return deletar(clienteEncontrado);
        }
        return false;
    }
}
