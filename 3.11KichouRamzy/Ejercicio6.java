import java.util.Scanner;

public class Ejercicio6 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce una cadena de texto");
    String cadena = teclado.nextLine().trim();

    String[] palabras = cadena.split("\\s+");

    for (int i = 0; i < palabras.length; i++) {
      System.out.println(palabras[i]);
    }
    teclado.close();
  }
}
