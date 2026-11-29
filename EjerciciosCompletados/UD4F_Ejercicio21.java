import java.util.Scanner;

public class UD4F_Ejercicio21 {
  private static final Scanner TECLADO = new Scanner(System.in);

  public static void main(String[] args) {
    int opcion;
    do {
      opcion = menu();
      switch (opcion) {
        case 1: {
          double r = pideRadio();
          System.out.println("Circunferencia: " + circunferencia(r));
          break;
        }
        case 2: {
          double r = pideRadio();
          System.out.println("Area: " + area(r));
          break;
        }
        case 3: {
          double r = pideRadio();
          System.out.println("Volumen: " + volumen(r));
          break;
        }
        case 4: {
          double r = pideRadio();
          System.out.println("Circunferencia: " + circunferencia(r));
          System.out.println("Area: " + area(r));
          System.out.println("Volumen: " + volumen(r));
          break;
        }
        case 5:
          System.out.println("Adios");
          break;
        default:
          System.out.println("Opcion no valida");
      }
    } while (opcion != 5);
    TECLADO.close();
  }

  public static int menu() {
    System.out.println("1. Circunferencia");
    System.out.println("2. Area");
    System.out.println("3. Volumen");
    System.out.println("4. Todas");
    System.out.println("5. Salir");
    System.out.print("Elige una opcion: ");
    return TECLADO.nextInt();
  }

  public static double pideRadio() {
    System.out.print("Introduce el radio: ");
    return TECLADO.nextDouble();
  }

  public static double circunferencia(double r) {
    return 2 * Math.PI * r;
  }

  public static double area(double r) {
    return Math.PI * r * r;
  }

  public static double volumen(double r) {
    return (4.0 / 3.0) * Math.PI * r * r * r;
  }
}
