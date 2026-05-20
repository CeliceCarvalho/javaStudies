package Equals;

public class Main {
    public static void main ( String args [ ] ) {
        PessoaFisica PF1 = new PessoaFisica ( "12345678998" , "Ricardo" );
        PessoaFisica PF2 = new PessoaFisica ( "98774112336" , "Ricardo" );
        PessoaFisica PF3 = new PessoaFisica ( "98774112336" , "Carlos" );

        //PF1 = PF2 ?
        System.out.println ( "Comparando PF1 e PF2" );
        System.out.println ( "  PF1.equals ( PF2 ) -> " + (PF1.hashCode() == PF2.hashCode()));
        //PF1 = PF3 ?
        System.out.println ( "Comparando PF1 e PF3" );
        System.out.println ( "  PF1.equals ( PF3 ) -> " + PF1.equals ( PF3 ) );
        //PF2 = PF3 ?
        System.out.println ( "Comparando PF2 e PF3" );
        System.out.println ( "  PF2.equals ( PF3 ) -> " + PF2.equals ( PF3 ) );
        System.out.println ( "  PF2 == PF3 -> " + ( PF2 == PF3 ) );
        //A1 = A2 ?
        
    }    
}