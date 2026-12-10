import java.util.Scanner;

public class UD4F_Ejercicio12 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce los kilometros");
    double km = teclado.nextDouble();
    double millas = kilometrosAMillas(km);
    System.out.println(km + " km son " + millas + " millas");
    teclado.close();
  }

  public static double kilometrosAMillas(double km) {
    return km * 0.621371;
  }
}
