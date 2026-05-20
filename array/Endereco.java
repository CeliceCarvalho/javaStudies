public class Endereco{
    private String pais;
    private String uf;
    private String cidade;
    private int cep;
    private String comp;
    private String rua;

    private String numero;

    public void definirPais(String pais){
        this.pais = pais;
    }

    public void definirUF(String uf){
        this.uf = uf;
    }

    public void definirCidade(String cidade){
        this.cidade = cidade;
    }

    public void definirRua(String rua){
        this.rua = rua;
    }

    public void definirNumero(String numero){
        this.numero = numero;
    }

    public void definirCep(int cep){
        this.cep = cep;
    }

    public void definirComplemento(String comp){
        this.comp = comp;
    }

    

    
}