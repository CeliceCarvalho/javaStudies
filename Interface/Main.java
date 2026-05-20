package Interface;

public class Main {
    public static void main(String[] args){
        Pagamento metodo1 = new Pix();
        Pagamento metodo2 = new CartaoCredito();

        metodo1.pagar(2);
        metodo2.pagar(3);
    }
}
