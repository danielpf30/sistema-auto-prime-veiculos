package model;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;
import java.util.UUID;

public class Funcionario implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String cpf;
    private String matricula;
    private String nome;
    private String cargo;
    private String telefone;
    private String email;
    private String senha;
    private double salario;

    public Funcionario(String cpf, String nome, String cargo, String telefone, String email, String senha, double salario) {
        this.matricula = "MAT-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase();
        setCpf(cpf);
        setNome(nome);
        setCargo(cargo);
        setTelefone(telefone);
        setEmail(email);
        setSenha(senha);
        setSalario(salario);
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O CPF não pode ser vazio.");
        }
        String cpfLimpo = cpf.replaceAll("[^0-9]", "");
        if (cpfLimpo.length() != 11) {
            throw new IllegalArgumentException("CPF inválido! Deve conter exatamente 11 números.");
        }
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O Nome é obrigatório.");
        }
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo){
        if (cargo == null || cargo.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O Cargo é obrigatório.");
        }
        this.cargo = cargo;
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty() || !email.contains("@")) {
            throw new IllegalArgumentException("Erro: Email inválido.");
        }
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        if (senha == null || senha.trim().length() < 4) {
            throw new IllegalArgumentException("Erro: A senha deve ter pelo menos 4 caracteres.");
        }
        this.senha = senha;
    }

    public double getSalario() { return salario; }

    public void setSalario(double salario) {
        if (salario <= 0) {
            throw new IllegalArgumentException("Erro: O salário deve ser maior que zero.");
        }
        this.salario = salario;
    }

    @Override
    public String toString() {
        return "Funcionário: " + nome +
                " | Matricula: " + matricula +
                " | CPF: " + cpf +
                " | Cargo: " + cargo +
                " | Salário: R$ " + salario;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return Objects.equals(cpf, that.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }
}
