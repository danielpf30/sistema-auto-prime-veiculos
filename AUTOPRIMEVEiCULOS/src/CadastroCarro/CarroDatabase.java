package CadastroCarro;
import  java.io.*;
import Veiculo.Carro;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.ArrayList;

public class CarroDatabase {
    public  static void salvarCarros(ArrayList<Carro> carros) throws IOException {
        try(BufferedWriter writer =new BufferedWriter(new FileWriter("carro.txt"))){
            for (Carro carro :carros){
                writer.write(carro.getId()+","+carro.getMarca()+","+carro.getModelo());
            }
            System.out.println("Carros salvo com sucesso!!");

        }catch (IOException e){
            System.out.println("Erro ao salvar carros "+e.getMessage());
        }
    }
    public static ArrayList<Carro> carregarCarros(){
        try(BufferedWriter writer =new BufferedWriter(new FileWriter("carros.txt"))){
            String line ;

            while ((line = reader.readLine)!=null){

            }
        }
    }

}
