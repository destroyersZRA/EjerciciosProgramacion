
/**
 * Ejercicio17
 */
import java.util.Scanner;

public class Ejercicio17 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce un numero");
    int numero = teclado.nextInt();

    while (numero != 0) {

      boolean primoOno = primoOno(numero);
      if (primoOno) {
        System.out.println("es primo");
      } else {
        System.out.println("no es primo");
      }
      System.out.println("introduce un numero");
      numero = teclado.nextInt();
    }
    teclado.close();

  }

  public static boolean primoOno(int numero) {
    boolean primoOno = true;
    if (numero < 2) {
      primoOno = false;
    }

    for (int i = 2; i < numero; i++) {
      if (numero % i == 0) {
        primoOno = false;
      }
    }
    return primoOno;

  }
}
