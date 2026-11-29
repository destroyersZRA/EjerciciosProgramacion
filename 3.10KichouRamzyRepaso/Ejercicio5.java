
/**
 * Ejercicio5
 */
import java.util.Scanner;

public class Ejercicio5 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    double suma = 0;

    double[] array = new double[20];
    for (int i = 0; i < array.length; i++) {
      System.out.println("introduce un numero para meterlo en el array ");
      double numero = teclado.nextDouble();

      array[i] = numero;

    }

    for (int i = 0; i < array.length; i++) {
      suma = suma + array[i];
    }

    double media = suma / array.length;
    System.out.println("la media de los numeros introducidos es " + media);
    teclado.close();
  }
}
