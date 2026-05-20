package Equals;

public class PessoaFisica {
    protected String CPF;
    protected String nome;

    public PessoaFisica( String CPF, String nome){
        this.nome = nome;
        setCPF(CPF);
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public String getNome(){
        return this.nome;
    }

    public void setCPF(String CPF){
        if(validarCPF(CPF))
            this.CPF = CPF;
        else
            System.out.println("CPF inválido!");
    }

    public String getCPF(){
        return this.CPF;
    }

    @Override
    public boolean equals(Object obj){
        if(this.CPF == ((PessoaFisica)obj).CPF)
            return true;
        else
            return false;
    }

    @Override
    public int hashCode() {
        return nome.hashCode();
    }

    @Override
    public String toString(){
        return String.format("Classe <%s> | Hash <%s>", "PessoaFisica", Integer.toHexString(this.hashCode()).toUpperCase());
    }

    private boolean validarCPF(String CPF){
        if(!(CPF.chars().allMatch(Character::isDigit))){
            System.out.println("O CPF possui caracteres não numéricos!");
            return false;
        } else if(CPF.length() != 11 || CPF.matches("[0]{11}|[1]{11}|[2]{11}|[3]{11}|[4]{11}|[5]{11}|[6]{11}|[7]{11}|[8]{11}|[9]{11}")){
            return false;
        }
        return true;
    }
}

  
