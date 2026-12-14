import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Ejercicio3
 */
public class Ejercicio3 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    // 1
    LocalTime inicioClases = LocalTime.of(8, 0);
    // 2.1
    boolean horaValida = false;
    int hora = -1;
    while (!horaValida) {
      try {
        System.out.printf("introduce una hora: (entre 0 y 23)");
        hora = teclado.nextInt();

        if (hora >= 0 && hora <= 23) {
          horaValida = true;
        } else {
          System.out.println("hora fuera de rango");

        }

      } catch (InputMismatchException excepcion1) {
        System.out.println("error: " + excepcion1.getMessage());

        teclado.nextLine();
      }

    }

    boolean minutoValido = false;

    int minuto = -1;
    while (!minutoValido) {
      try {
        System.out.printf("introduce un minuto: (entre 0 y 59 )");
        minuto = teclado.nextInt();

        if (minuto >= 0 && minuto <= 59) {
          minutoValido = true;
        } else {
          System.out.println("minuto fuera de rango");

        }

      } catch (InputMismatchException excepcion2) {
        System.out.println("error: " + excepcion2.getMessage());

        teclado.nextLine();
      }

    }
    // 3
    LocalTime horaMinutoValidos = LocalTime.of(hora, minuto);
    // 4

  }
}
