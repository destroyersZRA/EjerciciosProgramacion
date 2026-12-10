
/**
 * Ejercicio1
 */
import java.util.Scanner;

public class Ejercicio1 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int[] array = new int[10];
    for (int i = 0; i < array.length; i++) {

      System.out.println("introduce un numero para ponerlo en el array");
      int numero = teclado.nextInt();
      array[i] = numero;

    }
    for (int i = 0; i < array.length; i++) {
      System.out.println(array[i]);

    }

  }
}
