/**
 * Ejercicio18
 */
import java.util.Scanner;

public class Ejercicio18 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce el dni");
    int dni = teclado.nextInt();
    char letraDni = letraDni(dni);
    System.out.println("la letra que le corresponde al dni es " + letraDni);
    teclado.close();
    
  }

  public static char letraDni(int dni){
    String letras = "TRWAGMYFPDXBNJZSQVHLCKE";
    char letraEnString = letras.charAt(dni % 23);
    return letraEnString;


  }
}
