package Interface;

class Pix implements Pagamento {

    @Override
    public void pagar(double valor){
        System.out.println("Pagando com pix");
    }
}
