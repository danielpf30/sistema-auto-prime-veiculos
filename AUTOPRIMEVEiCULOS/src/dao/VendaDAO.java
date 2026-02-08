package dao;

import model.Venda;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class VendaDAO extends GenericDAO<Venda> {

    public VendaDAO() throws IOException {
        super("venda.bin");
    }

    public Venda buscarPorId(String id) throws IOException, ClassNotFoundException {

        for(Venda venda : getObjetos()){
            if(venda.getId().equals(id)){
                return venda;
            }
        }
        return null;
    }
    public Venda buscarPorVeiculo(String placa) throws IOException, ClassNotFoundException {

        for (Venda venda : getObjetos()) {
            if (venda.getVeiculo().getPlaca().equalsIgnoreCase(placa)) {
                return venda;
            }
        }
        return null;
    }

    public List<Venda> buscarPorCliente(String cpf) throws IOException, ClassNotFoundException {
        List<Venda> lista = new ArrayList<>();

        for (Venda venda : getObjetos()) {
            if (venda.getCliente().getCpf().equals(cpf)){
                lista.add(venda);
            }
        }
        return lista;
    }

    public List<Venda> buscarPorData(LocalDate dataBusca) throws IOException, ClassNotFoundException {
        List<Venda> lista = new ArrayList<>();

        for (Venda v : getObjetos()) {
            LocalDate dataVenda = LocalDate.from(LocalDateTime.from(v.dataVenda()));
            if (dataVenda.equals(dataBusca)) {
                lista.add(v);
            }
        }
        return lista;
    }

    public boolean deletarPorId(String id) throws IOException, ClassNotFoundException {
        Venda vendaEncontrada = buscarPorId(id);

        if (vendaEncontrada != null) {
            return deletar(vendaEncontrada);
        }
        return false;
    }


}
