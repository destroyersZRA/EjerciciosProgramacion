import java.util.Scanner;

public class UD4F_Ejercicio9 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce tres numeros enteros");
    int a = teclado.nextInt();
    int b = teclado.nextInt();
    int c = teclado.nextInt();
    int menor = minimo(minimo(a, b), c);
    System.out.println("El menor de los tres es " + menor);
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
