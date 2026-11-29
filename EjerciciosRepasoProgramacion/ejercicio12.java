package EjerciciosRepasoProgramacion;

/**
 * ejercicio12
 */
import java.util.Scanner;

public class ejercicio12 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce A");
    int base = teclado.nextInt();
    System.out.println("introduce B");
    int exponente = teclado.nextInt();
    int resultado = 1;
    for (int i = 1; i <= exponente; i++) {
      resultado = resultado * base;

    }

    System.out.println(resultado);
  }
}
