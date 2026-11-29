import java.util.Scanner;

public class UD4M_Ejercicio1 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.print("Primer nombre: ");
    String nombre1 = teclado.next();
    System.out.print("Segundo nombre: ");
    String nombre2 = teclado.next();
    System.out.println("Son iguales: " + comparaNombres(nombre1, nombre2));
    teclado.close();
  }

  public static boolean comparaNombres(String nombre1, String nombre2) {
    return nombre1.equals(nombre2);
  }
}
