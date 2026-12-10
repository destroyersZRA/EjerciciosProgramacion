import java.util.Scanner;

public class UD3B_Ejercicio3 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce el nombre");
    String nombre = teclado.nextLine().trim();
    System.out.println("Introduce el primer apellido");
    String apellido1 = teclado.nextLine().trim();
    System.out.println("Introduce el segundo apellido");
    String apellido2 = teclado.nextLine().trim();

    if (nombre.length() < 3 || apellido1.length() < 3 || apellido2.length() < 3) {
      System.out.println("Cada dato debe tener al menos 3 caracteres");
    } else {
      String codigo = nombre.substring(0, 3) + apellido1.substring(0, 3) + apellido2.substring(0, 3);
      System.out.println("Código de usuario: " + codigo.toUpperCase());
    }

    teclado.close();
  }
}
