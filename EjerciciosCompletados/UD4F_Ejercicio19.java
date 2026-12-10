import java.util.Scanner;

public class UD4F_Ejercicio19 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce x:");
    int x = teclado.nextInt();
    System.out.println("Introduce y:");
    int y = teclado.nextInt();
    System.out.println("Introduce z:");
    int z = teclado.nextInt();
    System.out.println(pitagoras(x, y, z) ? "Cumple Pitagoras" : "No cumple Pitagoras");
    teclado.close();
  }

  public static boolean pitagoras(int x, int y, int z) {
    return x * x + y * y == z * z;
  }
}
