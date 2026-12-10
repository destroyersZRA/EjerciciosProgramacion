import java.util.Scanner;

public class UD4M_Ejercicio5 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.print("Nombre del jugador: ");
    String nombre = teclado.next();
    System.out.print("Dorsal: ");
    int dorsal = teclado.nextInt();
    String posicion = posicionJugador(dorsal);
    if (posicion.equals("Número introducido incorrecto")) {
      System.out.println(posicion);
    } else {
      System.out.println(nombre + ", con el dorsal " + dorsal + " juega el próximo partido como " + posicion + ".");
    }
    teclado.close();
  }

  public static String posicionJugador(int dorsal) {
    if (dorsal < 1 || dorsal > 16) {
      return "Número introducido incorrecto";
    }
    if (dorsal == 1) {
      return "portero";
    } else if (dorsal <= 5) {
      return "defensa";
    } else if (dorsal <= 8) {
      return "centrocampista";
    } else if (dorsal <= 11) {
      return "delantero";
    }
    return "suplente";
  }
}
