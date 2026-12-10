package EjerciciosRepasoProgramacion;

/**
 * ejercicio2
 */
import java.util.Scanner;

public class ejercicio2 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce la hora del dia en la que estas ");
    int hora = teclado.nextInt();
    if (hora >= 6 && hora <= 12) {
      System.out.println("buenos dias");
    } else if (hora >= 13 && hora <= 20) {
      System.out.println("buenas tardes");
    } else {
      System.out.println("buenas noches");
    }

  }
}
