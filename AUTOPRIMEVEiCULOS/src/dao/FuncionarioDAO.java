package dao;

import model.Funcionario;

import java.io.IOException;
import java.util.Set;
import java.util.UUID;

public class FuncionarioDAO extends GenericDAO<Funcionario> {

    public FuncionarioDAO() throws IOException {
        super("funcionario.bin");

    }

    public Funcionario buscarPorCpf(String cpf) throws IOException, ClassNotFoundException {
        Set<Funcionario> funcionarios = getObjetos();

        for (Funcionario funcionario : funcionarios){
            if(funcionario.getCpf().equals(cpf)){
                return funcionario;
            }
        }
        return null;
    }

    public Funcionario buscarPorMatricula(UUID matricula) throws IOException, ClassNotFoundException {
        Set<Funcionario> funcionarios = getObjetos();

        for (Funcionario funcionario : funcionarios){
            if(funcionario.getMatricula().equals(matricula)){
                return funcionario;
            }
        }
        return null;
    }

    public Funcionario buscarPorEmail(String email) throws IOException, ClassNotFoundException {
        Set<Funcionario> funcionarios = getObjetos();

        for (Funcionario funcionario : funcionarios){
            if(funcionario.getEmail().equals(email)){
                return funcionario;
            }
        }
        return null;
    }

    public Funcionario autenticar(String matricula, String senha) throws IOException, ClassNotFoundException {
        Set<Funcionario> funcionarios = getObjetos();

        for (Funcionario funcionario : funcionarios){
            if (funcionario.getMatricula().equals(matricula) && funcionario.getSenha().equals(senha)){
                return funcionario;
            }
        }
        return null;
    }

    public boolean deletarPorCpf(String cpf) throws IOException, ClassNotFoundException {
        Set<Funcionario> funcionarios = getObjetos();

        for (Funcionario funcionario : funcionarios){
            if(funcionario.getCpf().equals(cpf)){
                return deletar(funcionario);
            }
        }
        return false;
    }
}
