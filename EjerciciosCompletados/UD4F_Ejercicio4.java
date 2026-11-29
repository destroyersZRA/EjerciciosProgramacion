import java.util.Scanner;

public class UD4F_Ejercicio4 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce un numero entero");
    int a = teclado.nextInt();
    int signo = dimeSigno(a);
    if (signo == -1) {
      System.out.println("El numero es negativo");
    } else if (signo == 0) {
      System.out.println("El numero es cero");
    } else {
      System.out.println("El numero es positivo");
    }
    teclado.close();
  }

  public static int dimeSigno(int a) {
    if (a < 0) {
      return -1;
    } else if (a == 0) {
      return 0;
    } else {
      return 1;
    }
  }
}
