
/**
 * Ejercicio7
 */
import java.util.Scanner;

public class Ejercicio7 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce el ancho del rectangulo");
    double ancho = teclado.nextDouble();
    System.out.println("introduce el alto del rectangulo");
    double altura = teclado.nextDouble();

    double perimetro = perimetroRectangulo(ancho, altura);
    double area = areaRectangulo(ancho, altura);

    System.out.println(perimetro);
    System.out.println(area);
    teclado.close();

  }

  public static double perimetroRectangulo(double ancho, double alto) {

    double perimetro = ancho + ancho + alto + alto;
    return perimetro;

  }

  public static double areaRectangulo(double ancho, double alto) {
    double area = ancho * alto;
    return area;

  }
}
