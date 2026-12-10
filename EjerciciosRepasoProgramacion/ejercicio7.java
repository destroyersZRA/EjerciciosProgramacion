package EjerciciosRepasoProgramacion;

/**
 * ejercicio7
 */
import java.util.Scanner;
public class ejercicio7 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce tu dia de nacimiento");
    int dia = teclado.nextInt();
    System.out.println("introduce tu mes de nacimiento en numero");
    int mes = teclado.nextInt();
    if(dia >= 21 && mes >=3 && dia <= 19 mes <= 4){


      System.out.println("eres un pederasta tipo aries");
    }
    
  }
}
