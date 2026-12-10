/*
 *
Necesitamos crear un programa para registrar sueldos de hombres y mujeres de una
empresa y detectar si existe brecha salarial entre ambos. El programa pedirá por teclado la
información de N personas distintas (valor también introducido por teclado). Para cada
persona, pedirá su género (0 para varón y 1 para mujer) y su sueldo. Esta información debe
guardarse en una única matriz. Luego se mostrará por pantalla el sueldo medio de cada
género.
 *
 */

import java.util.Scanner;

public class Ejercicio5 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce que numero de personas introduciras información");
    int n = teclado.nextInt();
    double[][] array = new double[n][2];
    int contadorHombres = 0;
    int contadorMujeres = 0;

    for (int i = 0; i < n; i++) {

      System.out.println("Introduce 0 para varon y 1 para mujer");
      int genero = teclado.nextInt();
      while (genero != 0 && genero != 1) {
        System.out.println("numero incorrecto porfavor introduce otro numero");
        genero = teclado.nextInt();

      }
      System.out.println("introduce tu sueldo ");
      double sueldo = teclado.nextDouble();

      array[i][0] = genero;
      array[i][1] = sueldo;
    }

    for (int i = 0; i < n; i++) {
      String nombreGenero;
      if (array[i][0] == 0) {
        nombreGenero = "varon";
        contadorHombres++;
      } else {

        nombreGenero = "mujer";
        contadorMujeres++;

      }
      System.out.println("Persona " + (i + 1) +
          " - Género: " + nombreGenero +
          " - Sueldo: " + array[i][1]);
      System.out.println();

    }
    double sumaHombre = 0;
    double sumaMujer = 0;

    for (int i = 0; i < n; i++) {
      if (array[i][0] == 0) {

        sumaHombre = sumaHombre + array[i][1];

      } else {

        sumaMujer = sumaMujer + array[i][1];

      }
    }

    if (contadorHombres > 0 && contadorMujeres > 0) {
      double mediaHombre = sumaHombre / contadorHombres;
      double mediaMujer = sumaMujer / contadorMujeres;
      System.out.println("media hombre: " + mediaHombre + "\nmedia mujer: " + mediaMujer);
      if (mediaHombre == mediaMujer) {

        System.out.println("No hay brecha salarial");
      } else if (mediaHombre > mediaMujer) {

        System.out.println("Hay brecha salarial favoreciendo al hombre");

      } else {
        System.out.println("hay brecha salarial favoreciendo a la mujer");

      }

    } else if (contadorHombres == 0) {
      System.out.println("no hay hombres para hacer la comparacion");

    } else {
      System.out.println("no hay mujeres para hacer la comparacion");
    }
    teclado.close();

  }

}
