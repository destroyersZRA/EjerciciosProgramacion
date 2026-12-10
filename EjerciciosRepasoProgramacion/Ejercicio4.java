package EjerciciosRepasoProgramacion;

/**
 * Ejercicio4
 */
import java.util.Scanner;

public class Ejercicio4 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce un numero(0 para salir)");

    int numero = teclado.nextInt();
    int contador = 0;
    int suma = 0;
    while (numero != 0) {
      if (numero > 0) {
        suma = suma + numero;
        contador++;

      } else {

        System.out.println("el numero debe ser positivo para hacer la suma");
      }
      System.out.println("introduce un numero (0 para salir)");
      numero = teclado.nextInt();

    }
    if (contador > 0) {

      double media = (double) suma / contador;
      System.out.println(suma);
      System.out.println(media);
      System.out.println("cantidad de numeros introducidos: " + contador);
    } else {

      System.out.println("no se introdujo ningun numero valido mayor que 0");
    }

    teclado.close();
  }
}
