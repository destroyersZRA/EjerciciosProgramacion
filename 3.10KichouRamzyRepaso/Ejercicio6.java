
/**
 * Ejercicio6
 */
import java.util.Scanner;

public class Ejercicio6 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce n");
    int n = teclado.nextInt();
    System.out.println("introduce m");
    int m = teclado.nextInt();

    int[] array = new int[n];

    for (int i = 0; i < array.length; i++) {
      array[i] = m;

    }

    for (int i = 0; i < array.length; i++) {
      System.out.println(array[i]);

    }
    teclado.close();
  }
}
