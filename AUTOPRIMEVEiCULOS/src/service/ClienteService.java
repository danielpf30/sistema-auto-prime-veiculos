package service;

import dao.ClienteDAO;
import model.Cliente;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class ClienteService {

    private ClienteDAO clienteDAO;

    public ClienteService() {
        try{
            this.clienteDAO = new ClienteDAO();;
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("Erro ao iniciar o banco de dados de clientes!");
        }
    }
    // Funcao pra validar os dados basicos, pra nao ter repetiçao de codigo
    private void validarCamposObrigatorios(Cliente cliente) throws Exception {

        if (cliente.getCpf() == null || cliente.getCpf().isEmpty()){
            throw new Exception("O cpf nao pode ser vazio!");
        }
        if (cliente.getNome() == null || cliente.getNome().isEmpty()){
            throw new Exception("O nome nao pode ser vazio!");
        }
        // Remove espaços e pontos para contar só os números
        String cpfLimpo = cliente.getCpf().replaceAll("[^0-9]", "");
        if (cpfLimpo.length() != 11) {
            throw new Exception("CPF inválido! Deve conter exatamente 11 números.");
        }
    }

    public void salvar(Cliente cliente) throws Exception {
        validarCamposObrigatorios(cliente);
        if (clienteDAO.buscarPorCpf(cliente.getCpf()) != null) {
            throw new Exception("Erro: Este CPF já está cadastrado no sistema!");
        }
        clienteDAO.salvar(cliente);
    }

    public Set<Cliente> listartodos() throws IOException, ClassNotFoundException {

      if (clienteDAO.getObjetos() == null){
          return new HashSet<>();
      }
      return clienteDAO.getObjetos();
    }

    public Cliente buscarPorCpf(String cpf) throws Exception {
        if (clienteDAO.getObjetos() == null){
            throw new Exception("Nenhum cliente encontrado!");
        }
        return clienteDAO.buscarPorCpf(cpf);
    }

    public  Cliente buscarPorEmail(String email) throws Exception {
        if (clienteDAO.getObjetos() == null){
            throw new Exception("Nenhum cliente encontrado!");
        }
        return clienteDAO.buscarPorEmail(email);
    }

    public void atualizar(Cliente cliente) throws Exception {
        validarCamposObrigatorios(cliente);

        if (clienteDAO.buscarPorCpf(cliente.getCpf()) == null) {
            throw new Exception("Cliente não encontrado para atualização.");
        }

        clienteDAO.atualizar(cliente);
    }

    public void deletar(String cpf) throws Exception {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new Exception("Informe o CPF para exclusão.");
        }

        if (clienteDAO.buscarPorCpf(cpf) == null) {
            throw new Exception("Cliente não encontrado com o CPF: " + cpf);
        }

        // Aqui podemos verificar se o cliente tem vendas antes de apagar, pra manter o historico.

        clienteDAO.deletarPorCpf(cpf);
    }
}
