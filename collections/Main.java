import java.util.ArrayList;

public class Main{
    public static void main(String[] args){
        ArrayList<Integer> lst_numeros = new ArrayList<>();
        lst_numeros.add(10);
        lst_numeros.add(4);
        lst_numeros.add(5);

        for(int i = 0; i< lst_numeros.size(); i++){
            System.out.println("Lista["+i+"] = "+lst_numeros.get(i));
        };

        lst_numeros.remove(0);

        System.out.println(lst_numeros.get(0));

        lst_numeros.set(1, 6);

        for(int i = 0; i< lst_numeros.size(); i++){
            System.out.println("Lista["+i+"] = "+lst_numeros.get(i));
        }

        String contem_element = lst_numeros.contains(4)?"Verdadeiro":"Falso";

        String esta_vazio = lst_numeros.isEmpty()?"Verdadeiro":"Falso";


        System.out.println("Tem 4?"+contem_element);
                System.out.println("Vazio?"+esta_vazio);



        lst_numeros.clear();
                String esta_vazio2 = lst_numeros.isEmpty()?"Verdadeiro":"Falso";

                System.out.println("Vazio?"+esta_vazio2);

    }
}