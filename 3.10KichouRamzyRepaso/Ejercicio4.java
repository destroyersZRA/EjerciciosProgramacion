
/**
 * Ejercicio4
 */
import java.util.Scanner;

public class Ejercicio4 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int[] array = new int[20];
    int sumaPositivos = 0;
    int sumaNegativos = 0;

    for (int i = 0; i < array.length; i++) {

      System.out.println("introduce un numero en el array");
      int numero = teclado.nextInt();
      array[i] = numero;

      if (array[i] >= 0) {
        sumaPositivos = sumaPositivos + array[i];

      } else {
        sumaNegativos = sumaNegativos + array[i];
      }

    }

    System.out.println("la suma de todos los numeros postivos es " + sumaPositivos);
    System.out.println("la suma de todos los numeros negativos es " + sumaNegativos);
    teclado.close();

  }
}
