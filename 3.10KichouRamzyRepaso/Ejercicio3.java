
/**
 * Ejercicio3
 */
import java.util.Scanner;

public class Ejercicio3 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    double[] array = new double[10];

    for (int i = 0; i < array.length; i++) {

      System.out.println("introduce un numero real en el array");
      array[i] = teclado.nextDouble();

    }

    double min = array[0];
    double max = array[0];

    for (int i = 1; i < array.length; i++) {

      if (array[i] > max) {

        max = array[i];

      }

      if (array[i] < min) {
        min = array[i];

      }

    }

    for (int i = 0; i < array.length; i++) {
      System.out.println(array[i]);

    }
    System.out.println("el numero min es " + min);
    System.out.println(" el numero max es " + max);

    teclado.close();

  }
}
