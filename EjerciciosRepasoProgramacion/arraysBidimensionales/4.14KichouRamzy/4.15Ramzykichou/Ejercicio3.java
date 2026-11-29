
/**
 * Ejercicio3
 */
import java.util.Scanner;

public class Ejercicio3 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce un mes");
    int mes = teclado.nextInt();
    String mesDia = indicaMesDias(mes);
    System.out.println(mesDia);
    teclado.close();

  }

  public static String indicaMesDias(int mes) {
    switch (mes) {
      case 1:
        return "Enero, 31 días";
      case 2:
        return "Febrero, 28 días";
      case 3:
        return "Marzo, 31 días";
      case 4:
        return "Abril, 30 días";
      case 5:
        return "Mayo, 31 días";
      case 6:
        return "Junio, 30 días";
      case 7:
        return "Julio, 31 días";
      case 8:
        return "Agosto, 31 días";
      case 9:
        return "Septiembre, 30 días";
      case 10:
        return "Octubre, 31 días";
      case 11:
        return "Noviembre, 30 días";
      case 12:
        return "Diciembre, 31 días";
      default:
        return "Mes incorrecto";
    }
  }
}
