package Instrumentos;

class Flauta implements Instrumento{
    public void tocar() {
        System.out.println("Tocando flauta");
    }

    public String getNome(){
        return "Flauta";
    }
}
