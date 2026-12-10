
/**
 * Ejercicio8
 */
import java.util.Scanner;

public class Ejercicio8 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    double[] array = new double[100];
    int contador = 0;
    System.out.println("introduce r");
    double r = teclado.nextDouble();
    for (int i = 0; i < array.length; i++) {

      double aleatorio = Math.random() * 1;
      array[i] = aleatorio;
      if (array[i] >= r) {
        contador++;
      }

    }
    System.out.println("hay " + contador + "numeros que son mayores que los que has introducido tu");
    teclado.close();

  }
}
