
/**
 * Ejercicio19
 */
import java.util.Scanner;

public class Ejercicio19 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int auxiliar = 0;
    int[] array = new int[8];
    for (int i = 0; i < array.length; i++) {
      System.out.println("introduce una puntuacion");
      int puntuacion = teclado.nextInt();
      array[i] = puntuacion;

    }

    for (int i = 0; i < array.length; i++) {
      for (int j = 0; j < array.length - 1 - i; j++) {

        if (array[j] < array[j + 1]) {
          auxiliar = array[j + 1];

          array[j + 1] = array[j];
          array[j] = auxiliar;

        }
      }

    }
    for (int i = 0; i < array.length; i++) {
      System.out.println(array[i]);

    }
    teclado.close();

  }
}
