import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Escola{
    //Atributos
    private String nome,CNPJ;   
    private Endereco endereco;
    private List discentes;
    //Métodos
    public Escola(String nome,String CNPJ){
        this.nome=nome;
        this.CNPJ=CNPJ;
        this.discentes=new ArrayList<Aluno>();
    }
    public void matricularAluno(Aluno novoAluno){
        discentes.add(novoAluno);
    } 
    public void trancarMatriculaAluno(Aluno aluno){
        discentes.remove(aluno);
    }
    }
