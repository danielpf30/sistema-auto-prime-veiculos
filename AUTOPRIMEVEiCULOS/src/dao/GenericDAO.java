package dao;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

public abstract class GenericDAO<T> {

    private String nomeArquivo;

    public GenericDAO(String nomeArquivo) throws IOException {
        this.nomeArquivo = nomeArquivo;
        File file = new File(nomeArquivo);
        if (!file.exists()) {
            file.createNewFile(); // Cria o arquivo se não existir
        }
    }

    // Método para salvar o objeto
    public boolean salvar(T objeto) throws IOException, ClassNotFoundException {
        Set<T> objetos = getObjetos();
        if (objetos.add(objeto)) { // Se o objeto não existir, adiciona ao conjunto
            return atualizarArquivo(objetos);
        }
        return false; // Retorna false caso o objeto já exista
    }

    // Método para obter os objetos do arquivo
    @SuppressWarnings("unchecked")
    public Set<T> getObjetos() throws IOException, ClassNotFoundException {
        File file = new File(nomeArquivo);
        if (file.length() == 0) {
            return new HashSet<>(); // Retorna um conjunto vazio se o arquivo estiver vazio
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(nomeArquivo))) {
            return (Set<T>) in.readObject();
        }
    }

    public boolean atualizar(T objeto) throws IOException, ClassNotFoundException {
        Set<T> objetos = getObjetos();
        if(objetos.remove(objeto) && objetos.add(objeto)){
            atualizarArquivo(objetos);
            return true;
        }
        return false;
    }

    private boolean atualizarArquivo(Set<T> objetos) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            out.writeObject(objetos);
            return true;
        }
    }

    // Método para remover um objeto
    public boolean deletar(T objeto) throws IOException, ClassNotFoundException {
        Set<T> objetos = getObjetos();
        if (objetos.remove(objeto)) { // Remove o objeto do conjunto
            return atualizarArquivo(objetos); // Salva o conjunto após a remoção
        }
        return false;
    }
}
