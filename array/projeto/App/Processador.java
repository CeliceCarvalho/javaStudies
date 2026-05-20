package projeto.App;

import projeto.Pagamento.Gateway;

public class Processador extends Gateway.Transacao {
    private String canal;

    public Processador(double valor, String canal){
        new Gateway("VISA").super(valor);
        this.canal = canal;
        System.out.println("Processador via [" + canal + "] pronto.");
    }

    @Override
    public void processar(){
        System.out.println("Canal: "+canal);
        super.processar();
    }

    public String getCanal(){
        return canal;
    }
}
