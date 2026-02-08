package model;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Objects;
import java.util.UUID;

public class Venda implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private String id;
    private double valor;
    private Veiculo veiculo;
    private LocalDateTime dataVenda;
    private Funcionario funcionario;
    private Cliente cliente;

    public Venda(double valor,LocalDateTime dataVenda,Veiculo veiculo, Funcionario funcionario, Cliente cliente) {
        this.id = UUID.randomUUID().toString();
        this.dataVenda = LocalDateTime.now();
        setValor(valor);
        setVeiculo(veiculo);
        setFuncionario(funcionario);
        setCliente(cliente);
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
        if (valor <= 0) {
            throw new IllegalArgumentException("Erro: O valor da venda deve ser maior que zero.");
        }
        this.valor = valor;
    }

    public LocalDateTime dataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDateTime dataVenda) {
        if (dataVenda == null) {
            throw new IllegalArgumentException("Erro: A data da venda é obrigatória.");
        }
        this.dataVenda = dataVenda;
    }

    public Funcionario getFuncionario() {
        return funcionario;
    }

    public void setFuncionario(Funcionario funcionario) {
        if (funcionario == null) {
            throw new IllegalArgumentException("Erro: A venda deve ter um vendedor responsável.");
        }
        this.funcionario = funcionario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Erro: A venda deve ter um cliente comprador.");
        }
        this.cliente = cliente;
    }

    public Veiculo getVeiculo() { return veiculo; }

    public void setVeiculo(Veiculo veiculo) {
        if (veiculo == null) {
            throw new IllegalArgumentException("Erro: A venda deve ter um veículo associado.");
        }
        this.veiculo = veiculo;
    }

    @Override
    public String toString() {
        // Formata a data para padrão brasileiro (dia/mês/ano)
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String dataFormatada = dataVenda.format(fmt);

        // Retorna um resumo útil para relatórios
        // Ex: "07/02/2026 | Veículo: Civic | Cliente: Maria | R$ 50000.0"
        return dataFormatada +
                " | Veículo: " + veiculo.getModelo() +
                " | Cliente: " + cliente.getNome() +
                " | Total: R$ " + valor;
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
