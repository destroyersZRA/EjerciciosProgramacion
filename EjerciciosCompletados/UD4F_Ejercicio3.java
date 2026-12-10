import java.util.Scanner;

public class UD4F_Ejercicio3 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce dos numeros enteros");
    int a = teclado.nextInt();
    int b = teclado.nextInt();
    int menor = minimo(a, b);
    System.out.println("El minimo es " + menor);
    teclado.close();
  }

  public static int minimo(int a, int b) {
    if (a < b) {
      return a;
    } else {
      return b;
    }
  }
}
