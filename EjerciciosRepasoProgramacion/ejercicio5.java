package EjerciciosRepasoProgramacion;

import java.util.Scanner;

/**
 * ejercicio5
 */
public class ejercicio5 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce un numero");
    int numero = teclado.nextInt();
    int factorial = 1;
    for (int i = 1; i <= numero; i++) {
      factorial = factorial * i;

    }
    System.out.println("el factorial del numero que has introducido es " + factorial);
    teclado.close();

  }
}
