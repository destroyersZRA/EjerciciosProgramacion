import java.util.Scanner;

public class UD4F_Ejercicio11 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce un numero entero");
    int numero = teclado.nextInt();
    tabla(numero);
    teclado.close();
  }

  public static void tabla(int numero) {
    for (int i = 1; i <= 10; i++) {
      System.out.println(numero + " x " + i + " = " + (numero * i));
    }
  }
}
