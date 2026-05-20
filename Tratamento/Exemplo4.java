public class Exemplo4{
    static void validarIdade(int idade) {
        if(idade < 0){
            throw new IllegalArgumentException("Idade não pode ser negativa: " + idade);
        }
        System.out.println("Idade Valida" + idade);        
    }

    public static void main(String[] args){
        try{
            validarIdade(-2);
        } catch (IllegalArgumentException e){
            System.out.println("Erro de validação: " + e.getMessage());
        }
    }
}