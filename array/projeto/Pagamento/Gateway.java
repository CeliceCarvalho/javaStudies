package projeto.Pagamento;

public class Gateway {
    private String bandeira;

    public Gateway(String bandeira){
        this.bandeira = bandeira;
        System.out.println("Gateway ["+bandeira+"] inicializado");
    }

    public String getBandeira(){
        return bandeira;
    }

    public boolean autorizar(double valor){
        System.out.println("Gateway autorizando R$"+valor+);
        return valor>0 && valor<=10000;
    }

    public class Transacao{
        private double valor;
        private String status;

        public Transacao(double valor){
            this.valor = valor;
            this.status = "PENDENTE";
            System.out.println("Transacao criada: R$"+valor);
        }

        public void processar(){
            if(autorizar(valor)){
                status="APROVADA";
                System.out.println("Transacao criada:  R$"+valor);
            } else {
                status = "NEGADA";
                System.out.println("Transacao negada: R$"+valor);
            }
        }

        public String getResumo(){
            return "Bandeira: " + getBandeira() + " | Valor: " + valor + " | Status: " + status;
        }
    }
}
