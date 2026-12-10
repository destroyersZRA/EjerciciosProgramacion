import java.util.Scanner;

public class UD4F_Ejercicio14 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce el carácter");
    char c = teclado.next().charAt(0);
    System.out.println("Introduce el numero de lineas");
    int lineas = teclado.nextInt();
    triangulo(c, lineas);
    teclado.close();
  }

  public static void triangulo(char c, int lineas) {
    for (int i = 1; i <= lineas; i++) {
      for (int j = 1; j <= i; j++) {
        System.out.print(c);
      }
      System.out.println();
    }
  }
}
