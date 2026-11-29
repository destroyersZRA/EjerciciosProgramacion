
/**
 * Ejercicio7
 */
import java.util.Scanner;

public class Ejercicio7 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce P ");
    int p = teclado.nextInt();
    System.out.println("introduce Q ");
    int q = teclado.nextInt();
    int[] array;
    if (p > q) {
      array = new int[p - q + 1];
      for (int i = 0; i < array.length; i++) {
        array[i] = q;
        q++;

      }
    } else {
      array = new int[q - p + 1];
      for (int i = 0; i < array.length; i++) {
        array[i] = p;
        p++;
      }
    }
    for (int i = 0; i < array.length; i++) {
      System.out.println(array[i]);
    }
    teclado.close();

  }
}
