import java.util.Scanner;

public class Ejercicio2 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce la cantidad de productos que vas a comprar");
    int cantidad = teclado.nextInt();
    System.out.println("introduce el valor del producto por precio unitario");
    double precio = teclado.nextDouble();
    System.out.println("introduce el descuento en porcentaje");
    int descuento = teclado.nextInt();
    teclado.nextLine();
    System.out.println("como se llama el producto que quieres comprar");
    String nombreProducto = teclado.nextLine();

    double precioTotal = precio * cantidad;
    double precioDescuento = productosDescuento(precio, cantidad, descuento);

    System.out.printf(
        "usted ha adquirido %d de productos %s, a un precio de %.2f euros la unidad. %nEl precio a pagar es %.2f, pero al aplicarle el descuento del %d%% el precio final a pagar es: %.2f",
        cantidad, nombreProducto, precio, precioTotal, descuento, precioDescuento);
    teclado.close();

  }

  public static double productosDescuento(double precio, int cantidad, int descuento) {

    double precioTotal = precio * cantidad;
    double precioDescuento = (double) descuento * precioTotal / 100;
    double precioDespuesDescuento = precioTotal - precioDescuento;

    return precioDespuesDescuento;
  }
}
