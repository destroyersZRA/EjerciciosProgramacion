import java.util.Scanner;

public class UD4F_Ejercicio13 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce la cantidad sin descuento");
    double precioSin = teclado.nextDouble();
    System.out.println("Introduce la cantidad con descuento");
    double precioCon = teclado.nextDouble();
    double descuento = porcentajeDescuento(precioSin, precioCon);
    System.out.println("El descuento es del " + descuento + " %");
    teclado.close();
  }

  public static double porcentajeDescuento(double precioSin, double precioCon) {
    return (precioSin - precioCon) / precioSin * 100;
  }
}
