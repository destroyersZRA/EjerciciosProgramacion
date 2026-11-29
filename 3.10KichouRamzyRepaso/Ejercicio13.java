
/**
 * Ejercicio13
 */
import java.util.Scanner;

public class Ejercicio13 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce el numero de valores que quieres crear");
    int n = teclado.nextInt();
    int[] array = new int[n];
    System.out.println("introduce V");
    int v = teclado.nextInt();
    System.out.println("introduce I");
    int I = teclado.nextInt();
    int suma = 0;
    for (int i = 0; i < array.length; i++) {
      array[i] = v + suma;

      suma = suma + I;

    }
    for (int i = 0; i < array.length; i++) {
      System.out.println(array[i]);
    }
    teclado.close();

  }
}
