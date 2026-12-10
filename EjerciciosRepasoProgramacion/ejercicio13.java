package EjerciciosRepasoProgramacion;

/**
 * ejercicio13
 */
import java.util.Scanner;

public class ejercicio13 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("piensa en un numero del 1 al 100 y lo intentare adivinar");
    int adivinanzaPrimera = 50;
    int max = 100;
    int min = 0;
    boolean condicion = true;
    while (condicion) {
      System.out.println("tu numero es?" + adivinanzaPrimera);
      String adivinanza = teclado.nextLine();

      if (adivinanza.equals("igual")) {
        System.out.println("He adivinado tu numerooooo");
        break;

      } else if (adivinanza.equals("mayor")) {
        min = adivinanzaPrimera;
        adivinanzaPrimera = (max + min) / 2;
      } else if (adivinanza.equals("menor")) {
        max = adivinanzaPrimera;
        adivinanzaPrimera = (max + min) / 2;

      }

    }
    teclado.close();
  }
}
