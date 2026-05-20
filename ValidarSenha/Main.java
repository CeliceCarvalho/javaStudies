package ValidarSenha;

public class Main {
    public static void main (String[] args){
        System.out.println("Entre com uma senha: ");
        String senha = "****2*";

        try{
            validarSenha(senha);
            System.out.println("Senha valida!");
        } catch (SenhaInvalidaExcecao e){
            System.out.println("Erro: " + e.getMessage());
        }
    }

    public static void validarSenha(String senha) throws SenhaInvalidaExcecao{
        if(senha.length() < 5){
            throw new SenhaInvalidaExcecao("A senha deve ter no mínimo 5 caracteres");
        }
        if (!senha.matches(".*\\d.*")) {
            throw new SenhaInvalidaExcecao("A senha deve conter, no mínimo, 1 digito");
        }
    }
}

class SenhaInvalidaExcecao extends Exception{
    public SenhaInvalidaExcecao(String mensagem){
        super(mensagem);
    }

}