package Interface;
class CartaoCredito implements Pagamento{
    public void pagar(double valor){
        System.out.println("Pagando com Cartão de credito");
    }
}