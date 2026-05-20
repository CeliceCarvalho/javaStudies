import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        ArrayList<String> nomes = new ArrayList<>();

    nomes.add("Ana");       // [Ana]
    nomes.add("Carlos");    // [Ana, Carlos]
    nomes.add("Diego");     // [Ana, Carlos, Diego]
    nomes.add("Beatriz");   // [Ana, Carlos, Diego, Beatriz] ✅ cresceu!

    nomes.remove("Carlos"); // [Ana, Diego, Beatriz]

    for(String nome: nomes ){
        System.out.println(nome); 
    }// Ana  (índice começa em 0)
    System.out.println(nomes.size()); // 3
    }
}