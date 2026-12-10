
/**
 * Ejercicio2
 */
import java.util.Scanner;

public class Ejercicio2 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce la primera cadena");
    String cadena1 = teclado.nextLine().trim();
    System.out.println("introduce la segunda cadena");
    String cadena2 = teclado.nextLine().trim();

    if (cadena1.equals(cadena2)) {
      System.out.println("estas cadenas de caracteres son iguales");

    } else {
      System.out.println("estas cadenas de caracteres no son iguales");
    }

    if (cadena1.equalsIgnoreCase(cadena2)) {
      System.out.println("son iguales sin diferenciar mayusculas y minusculas");

    } else {
      System.out.println("no son iguales sin diferenciar mayusculas y minusculas");
    }
    teclado.close();

  }
}
