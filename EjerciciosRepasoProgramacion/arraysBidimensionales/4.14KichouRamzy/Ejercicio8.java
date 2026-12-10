
/**
 * Ejercicio8
 */
import java.util.Scanner;

public class Ejercicio8 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce n");
    int n = teclado.nextInt();

    int sumatorio = suma1aN(n);
    int producto1aN = producto1aN(n);
    double intermedio1aN = intermedio1aN(n);

    System.out.println("el sumatorio es " + sumatorio);
    System.out.println("el producto1aN es " + producto1aN);
    System.out.println("el intermedio1aN es " + intermedio1aN);
    teclado.close();
  }

  public static int suma1aN(int n) {
    int suma = 0;
    for (int i = 1; i <= n; i++) {
      suma = suma + i;
    }
    return suma;

  }

  public static int producto1aN(int n) {
    int producto = 1;
    for (int i = 1; i <= n; i++) {
      producto = producto * i;
    }
    return producto;
  }

  public static double intermedio1aN(int n) {
    double intermedio = (n + 1) / 2.0;
    return intermedio;

  }

}
