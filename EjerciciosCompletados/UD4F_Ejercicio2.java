import java.util.Scanner;

public class UD4F_Ejercicio2 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce tu edad");
    int edad = teclado.nextInt();
    if (esMayorEdad(edad)) {
      System.out.println("Eres mayor de edad");
    } else {
      System.out.println("Eres menor de edad");
    }
    teclado.close();
  }

  public static boolean esMayorEdad(int a) {
    return a >= 18;
  }
}
