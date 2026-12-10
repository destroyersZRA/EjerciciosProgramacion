import java.util.Scanner;

public class Ejercicio5 {
  public static void main(String[] args) {

    Scanner teclado = new Scanner(System.in);
    int contador;
    int cantidadDeCeros = 0;
    int contadorPositivos = 0;
    int contadorNegativos = 0;
    int sumaPositivos = 0;
    int sumaNegativos = 0;
    for (contador = 1; contador <= 10; contador++) {
      System.out.println("Introduce un numero");
      int numeros = teclado.nextInt();
      if (numeros > 0) {
        sumaPositivos = sumaPositivos + numeros;
        contadorPositivos++;

      } else if (numeros < 0) {
        sumaNegativos = sumaNegativos + numeros;
        contadorNegativos++;
      } else {

        cantidadDeCeros++;
      }

    }
    if (contadorPositivos > 0) {
      double media = (double) sumaPositivos / contadorPositivos;
      System.out.println("la media de positivos es " + media);

    } else {
      System.out.println("no se ha introducido ningun numero positivo");
    }

    if (contadorNegativos > 0) {

      double mediaNegativos = (double) sumaNegativos / contadorNegativos;
      System.out.println("la media de negativos es " + mediaNegativos);

    } else {
      System.out.println("no se ha introducido ningun numero negativo");
    }

    System.out.println("la cantidad de ceros es " + cantidadDeCeros);
    teclado.close();

  }
}
