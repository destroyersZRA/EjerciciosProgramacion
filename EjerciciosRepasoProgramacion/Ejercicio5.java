package EjerciciosRepasoProgramacion;

/**
 * Ejercicio5
 */
import java.util.Scanner;

public class Ejercicio5 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int sumaPositivos = 0;
    int sumaNegativos = 0;
    int contadorDePositivos = 0;
    int contadorDeNegativos = 0;
    int contadorDeCeros = 0;
    for (int i = 0; i < 10; i++) {
      System.out.println("introduce un numero");
      int numeros = teclado.nextInt();
      if (numeros > 0) {
        sumaPositivos = sumaPositivos + numeros;
        contadorDePositivos++;

      } else if (numeros < 0) {

        sumaNegativos = sumaNegativos + numeros;
        contadorDeNegativos++;

      } else {
        contadorDeCeros++;

      }

    }
    if (contadorDePositivos > 0) {

      double mediaPositivos = (double) sumaPositivos / contadorDePositivos;
      System.out.println("la media de los numeros positivos es " + mediaPositivos);
    }
    if (contadorDeNegativos > 0) {

      double mediaNegativos = (double) sumaNegativos / contadorDeNegativos;
      System.out.println("la suma de los numero snegativos es " + mediaNegativos);
    }
    if (contadorDeCeros > 0) {

      System.out.println("se han introducido un total de estos ceros " + contadorDeCeros);
    }
    teclado.close();

  }
}
