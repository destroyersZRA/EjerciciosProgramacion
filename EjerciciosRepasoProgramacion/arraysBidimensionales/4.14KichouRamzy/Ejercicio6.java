import java.util.Scanner;

public class Ejercicio6 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce un precio");
    double precio1 = teclado.nextDouble();
    System.out.println("introduce un precio");
    double precio2 = teclado.nextDouble();
    System.out.println("introduce un precio");
    double precio3 = teclado.nextDouble();
    System.out.println("introduce un precio");
    double precio4 = teclado.nextDouble();
    System.out.println("introduce un precio");
    double precio5 = teclado.nextDouble();

    double precio1ConIva = precioConIVA(precio1);
    double precio2ConIva = precioConIVA(precio2);
    double precio3ConIva = precioConIVA(precio3);
    double precio4ConIva = precioConIVA(precio4);
    double precio5ConIva = precioConIVA(precio5);

    System.out.println(precio1ConIva);
    System.out.println(precio2ConIva);
    System.out.println(precio3ConIva);
    System.out.println(precio4ConIva);
    System.out.println(precio5ConIva);
    teclado.close();

  }

  public static double precioConIVA(double precio) {

    double iva = (precio * 21) / 100;
    double precioConIVA = precio + iva;
    return precioConIVA;

  }

}
