package model;

import java.io.Serial;
import java.io.Serializable;
import java.time.Year;
import java.util.Objects;

public class Veiculo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    private int ano;
    private String marca;
    private String modelo;
    private double preco;
    private String placa;
    private boolean disponivel;

    public Veiculo(String marca, String modelo,double preco, int ano , String placa){
        setPlaca(placa);
        setMarca(marca);
        setModelo(modelo);
        setAno(ano);
        setPreco(preco);
        this.disponivel = true;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        int anoAtual = Year.now().getValue();
        if (ano < 1886 || ano > anoAtual + 1) {
            throw new IllegalArgumentException("Erro: Ano inválido (" + ano + ").");
        }
        this.ano = ano;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: A marca é obrigatória.");
        }
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: O modelo é obrigatório.");
        }
        this.modelo = modelo;
    }
    public double getPreco() {
        return preco;
    }
    public void setPreco(double preco) {
        if (preco <= 0) {
            throw new IllegalArgumentException("Erro: O preço do veículo deve ser positivo.");
        }
        this.preco = preco;
    }
    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("Erro: A placa é obrigatória.");
        }
        this.placa = placa.toUpperCase();
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return modelo + " - " + placa + " (R$ " + preco + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Veiculo veiculo = (Veiculo) o;
        return Objects.equals(placa, veiculo.placa);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(placa);
    }
}
