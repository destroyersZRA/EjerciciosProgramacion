package EjerciciosRepasoProgramacion;

/**
 * Ejercicio7
 */
import java.util.Scanner;

public class Ejercicio7 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int intentos = 0;
    int codigo = (int) (Math.random() * 3);
    while (intentos < 4) {
      System.out.println("introduce el codigo de la caja fuerte");
      int intentoCodigo = teclado.nextInt();
      if (intentoCodigo == codigo) {

        System.out.println("felicidades abriste la caja");
        break;
      } else {
        System.out.println("este no es el codigo para abrir la caja");

      }

      intentos++;
    }
    teclado.close();

  }
}
