package model;

import java.io.Serial;
import java.io.Serializable;
import java.time.Year;
import java.util.Objects;
import java.util.UUID;

public class Veiculo implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String id;
    private int ano;
    private String marca;
    private String modelo;
    private String placa;
    private boolean disponivel;

    public Veiculo(String marca, String modelo, int ano , String placa){
        this.marca = marca;
        this.modelo = modelo;
        int anoAtual = Year.now().getValue();
        if (ano < 1800 || ano > anoAtual + 1) {
            // 1800 = Primeiro carro do mundo.
            // anoAtual + 1 = Modelo do ano que vem
            throw new IllegalArgumentException("Ano inválido para um veículo.");
        }
        this.placa = placa;
        this.disponivel = true;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return "Veiculo{" +
                "id='" + id + '\'' +
                ", ano=" + ano +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", placa='" + placa + '\'' +
                ", disponivel=" + disponivel +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Veiculo veiculo = (Veiculo) o;
        return Objects.equals(id, veiculo.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
