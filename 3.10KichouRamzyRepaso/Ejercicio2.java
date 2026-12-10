
/**
 * Ejercicio2
 */
import java.util.Scanner;

public class Ejercicio2 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int suma = 0;
    int[] array = new int[10];
    for (int i = 0; i < array.length; i++) {
      System.out.println("introduce un numero para ponerlo en el array");
      int numero = teclado.nextInt();
      array[i] = numero;
      suma = suma + array[i];

    }
    System.out.println("la suma de todos estos numeros del array es " + suma);
    teclado.close();

  }
}
