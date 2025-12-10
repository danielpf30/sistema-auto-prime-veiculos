package CadastroCarro;

import Veiculo.Carro;

import java.util.ArrayList;

public class CarroController {
    private ArrayList<Carro> carros=new ArrayList<>();

    public void cadastrarCarro(Carro carro){
        carros.add(carro);
        System.out.println("Carro cadastrado com sucesso: "+carro);
    }
    public void listarCarro(){
        if(carros.isEmpty()){
            System.out.println("Não há carro cadastrado!!");
        }
        else {
            for(Carro carro:carros){
                System.out.println("Carros castrados");
                System.out.println(carro);
            }
        }

    }
    public Carro consultarCarroPorPlaca(String placa){
        for(Carro carro : carros){
            if(carro.getPlaca().equals(placa)){
                return carro;
            }
        }
        return null;
    }

    public void atualizarStatusCarro(String placa,boolean disponivel){
        Carro carro=consultarCarroPorPlaca(placa);
        if(carro !=null){
            carro.setDisponivel(disponivel);
            System.out.println("Status do carro atualizado: "+ carro);
        }
        else {
            System.out.println("Carro  não encontrado!!");
        }
    }
    public void removerCarro(String placa){
        Carro carro = consultarCarroPorPlaca(placa);
        if(carro!=null){
            carros.remove(carro);
            System.out.println("Carro excluído com sucesso: "+carro);
        }else {
            System.out.println("Carro não encontrado!!");
        }
    }
    public void salvarCarroEmarquivo(){
        CarroDatabase.salvarCarros(carros);
    }
    public void carregarCarrosDoArquivo(){
        this.carros=CarroDatabase.carregarCarros();
    }

}
