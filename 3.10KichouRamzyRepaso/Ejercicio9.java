
/**
 * Ejercicio9
 */
import java.util.Scanner;

public class Ejercicio9 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int[] array = new int[100];
    System.out.println("introduce n");
    int n = teclado.nextInt();
    for (int i = 0; i < array.length; i++) {
      int aleatorio = 1 + (int) (Math.random() * 10);
      array[i] = aleatorio;

    }

    for (int i = 0; i < array.length; i++) {
      if (array[i] == n) {

        System.out.println("tu numero aparece en la posicion " + i);

      }

    }
    teclado.close();
  }
}
