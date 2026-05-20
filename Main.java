import java.util.Calendar;

public class Main {
    //Atributos
       private static Aluno aluno;
       private static Endereco endereco;
       //Método main
       public static void main (String args[]) {
           int idade;
           Calendar data = Calendar.getInstance();
           data.set(1980, 10, 23);
           endereco = new Endereco ();
           endereco.definirPais("Brasil");
           endereco.definirUF("RJ");
           endereco.definirCidade ("Rio de Janeiro");
           endereco.definirRua("Avenida Rio Branco");
           endereco.definirNumero("156A");
           endereco.definirCep(20040901);
           endereco.definirComplemento("Bloco 03 - Ap 20.005");
           aluno = new Aluno ("Marco Antônio", data ,901564098 , endereco);
           aluno.atualizarIdade();
           idade = aluno.recuperarIdade();
           System.out.println("aluno 1:"+aluno.recuperarNome()+" idade:"+aluno.recuperarIdade());

           Aluno aluno2 = new Aluno("")
       }
}
