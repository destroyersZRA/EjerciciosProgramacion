package EjerciciosRepasoProgramacion;

/**
 * ejercicio10
 */
import java.util.Scanner;

public class ejercicio10 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce una nota (-1 para salir)");
    int notas = teclado.nextInt();
    int contadorDeDiez = 0;

    while (notas != -1) {
      if (notas == 10) {

        contadorDeDiez++;

      }
      if (notas == -1) {

        break;
      }
      if (notas < -1 || notas > 10) {

        System.out.println("introduce una nota valida o -1 para salir");
        notas = teclado.nextInt();
      }
      System.out.println("introduce una nota (-1 para salir)");
      notas = teclado.nextInt();

    }
    System.out.println("has introducido esta cantidad de dieces " + contadorDeDiez);
  }

}
