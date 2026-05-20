package Instrumentos;

class Violao implements Instrumento{
    public void tocar(){
        System.out.println("Tocando Violao");
    }

    public String getNome(){
        return "Violao";
    }
}
