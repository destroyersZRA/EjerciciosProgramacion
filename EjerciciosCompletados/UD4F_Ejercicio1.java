import java.util.Scanner;

public class UD4F_Ejercicio1 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce dos numeros reales");
    double a = teclado.nextDouble();
    double b = teclado.nextDouble();
    double resultado = multiplica(a, b);
    System.out.println("El resultado de la multiplicacion es " + resultado);
    teclado.close();
  }

  public static double multiplica(double a, double b) {
    return a * b;
  }
}
