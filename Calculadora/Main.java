package Calculadora;

import java.util.Scanner;

public class Main {
    public static void main ( String args [ ] ) {
        int dividendo, divisor;
        String controle = "s";
	        
        Calculadora calc = new Calculadora ( );
        Scanner s = new Scanner ( System.in );
        do {    
            System.out.println ( "Entre com o dividendo." );
            dividendo = s.nextInt();
            System.out.println ( "Entre com o divisor." );
            divisor = s.nextInt();

            try{
                System.out.println ( "O quociente é: " + calc.divisao ( dividendo , divisor ) );

            } catch (ArithmeticException e ){
                System.out.println("Erro: " + e.getMessage());
            }
            System.out.println ( "Repetir?" );
            controle = s.next().toString();
        } while ( !controle.equals( "n" ) );
        s.close();
    }    
}
class Calculadora {
    public int divisao ( int dividendo , int divisor )
    {
        try {
            if ( divisor == 0 )
                throw new ArithmeticException ( "Divisor nulo." );
        } finally {
            System.out.println("Operação encerrada");
        }
        return dividendo / divisor;
    }
} 
