package Tratamento;

import java.io.FileReader;
import java.io.IOException;

public class Exemplo3 {
    static void lerArquivo(String caminho) throws IOException{
        FileReader arquivo = new FileReader(caminho);
        System.out.println("Arquivo Aberto!");
        arquivo.close();
    }

    public static void main(String[] args){
        try{
            lerArquivo("Exemplo3.java");
        } catch (IOException e){
            System.out.println("Arquivo não encontrado: " + e.getMessage());
        }
    }
}
