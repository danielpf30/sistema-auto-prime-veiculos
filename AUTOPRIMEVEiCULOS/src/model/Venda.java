package model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

public class Venda implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String id;
    private double valor;
    private Veiculo veiculo;
    private LocalDate dataVenda;
    private Funcionario funcionario;
    private Cliente cliente;

    public Venda(double valor,Veiculo veiculo, Funcionario funcionario, Cliente cliente) {
        // Gera um ID unico automaticamente assim que cria a venda
        this.id = UUID.randomUUID().toString();
        this.valor = valor;
        this.veiculo = veiculo;
        // Pega a data/hora exata do momento da venda
        this.dataVenda = LocalDate.now();
        this.funcionario = funcionario;
        this.cliente = cliente;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        this.funcionario = funcionario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Veiculo getVeiculo() { return veiculo; }

    public void setVeiculo(Veiculo veiculo) { this.veiculo = veiculo; }


    @Override
    public String toString() {
        return "Venda{" +
                "id='" + id + '\'' +
                ", valor=" + valor +
                ", veiculo=" + veiculo +
                ", dataVenda=" + dataVenda +
                ", funcionario=" + funcionario +
                ", cliente=" + cliente +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Venda venda = (Venda) o;
        return Objects.equals(id, venda.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
