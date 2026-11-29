
/**
 * Ejercicio10
 */
import java.util.Scanner;

public class Ejercicio10 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce n");
    int n = teclado.nextInt();
    double[] array = new double[n];
    int contadorMayorMedia = 0;
    int contadorMenorMedia = 0;
    double suma = 0;

    for (int i = 0; i < array.length; i++) {

      System.out.println("introduce una altura ");
      double altura = teclado.nextDouble();
      array[i] = altura;
    }
    double max = array[0];
    double min = array[0];
    for (int i = 0; i < array.length; i++) {

      if (array[i] > max) {

        max = array[i];
      }
      if (array[i] < min) {
        min = array[i];

      }
      suma = suma + array[i];

    }

    double media = suma / n;
    System.out.println("la altura min es " + min + " la altura max es " + max + "la media es " + media);
    teclado.close();
    for (int i = 0; i < array.length; i++) {
      if (array[i] > media) {
        contadorMayorMedia++;
      } else if (array[i] < media) {
        contadorMenorMedia++;

      }

    }
    System.out.println("hay este numero de personas por encima de la media " + contadorMayorMedia
        + "\nhay este numero de personas por debajo de la media " + contadorMenorMedia);

  }

}
