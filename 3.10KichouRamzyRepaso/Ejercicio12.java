
/**
 * Ejercicio12
 */
import java.util.Scanner;

public class Ejercicio12 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int[] array = new int[10];
    System.out.println("a.Mostrar valores. \nb.Introducir valor. \nc.Salir.");
    String respuesta = teclado.nextLine();

    while (!respuesta.equals("c")) {
      if (respuesta.equals("a")) {
        for (int i = 0; i < array.length; i++) {
          System.out.println(array[i]);

        }

      } else if (respuesta.equals("b")) {
        System.out.println("introduce un valor");
        int valor = teclado.nextInt();
        System.out.println("introduce una posicion");
        int posicion = teclado.nextInt();
        teclado.nextLine();
        if (posicion <= 9 && posicion >= 0) {

          array[posicion] = valor;
        } else {
          System.out.println("esto no esta entre el rango de posiciones");
        }

      }
      System.out.println("a.Mostrar valores. \nb.Introducir valor. \nc.Salir.");
      respuesta = teclado.nextLine();
    }
    System.out.println("se cerro el programa");
    teclado.close();

  }
}
