package Instrumentos;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Instrumento> instrumentos = new ArrayList<>();

        instrumentos.add(new Violao());
        instrumentos.add(new Flauta());
        instrumentos.add(new Flauta());
        instrumentos.add(new Violao());

        for(Instrumento instrumento : instrumentos){
            instrumento.tocar();
        }

        buscarInstrumento(instrumentos, "Violao");
    }

    private static void buscarInstrumento(List<Instrumento> instrumentos, String nome){
        for(Instrumento instrumento : instrumentos){
            if(instrumento.getNome().equals(nome)){
                System.out.println("Encontrado: " + instrumento.getNome());
            }
        }
    }
}
