
/**
 * ejercicio19
 */
import java.util.Scanner;

public class ejercicio19 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int[] array = new int[8];
    for (int i = 0; i < array.length; i++) {
      System.out.println("introduce un numero");
      int numero = teclado.nextInt();

      while (numero < 1000 || numero > 2800) {
        System.out.println("este numero no es valido introduce un numero valido");
        numero = teclado.nextInt();

      }
      array[i] = numero;

    }
    for (int i = 0; i < array.length; i++) {

      for (int j = 0; j < array.length - 1; j++) {
        if (array[j] < array[j + 1]) {
          int temporal = array[j];
          array[j] = array[j + 1];
          array[j + 1] = temporal;

        }

      }

    }

    for (int i = 0; i < array.length; i++) {

      System.out.println(array[i]);
    }

  }

}
