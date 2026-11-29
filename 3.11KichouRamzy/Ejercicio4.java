
import java.util.Scanner;

public class Ejercicio4 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    final int ALUMNOS = 4;
    final int ASIGNATURAS = 5;
    int[][] array = new int[ALUMNOS][ASIGNATURAS];

    int n = 1;

    for (int i = 0; i < ALUMNOS; i++) {
      System.out.println("alumno " + n);

      for (int j = 0; j < ASIGNATURAS; j++) {

        System.out.println("introduce la nota de la asignatura");
        int nota = teclado.nextInt();
        array[i][j] = nota;

      }
      n++;
    }
    n = 1;

    for (int i = 0; i < ALUMNOS; i++) {
      int min = array[i][0];
      int max = array[i][0];
      int suma = 0;
      System.out.print("alumno" + n + " ");

      for (int j = 0; j < ASIGNATURAS; j++) {

        if (array[i][j] > max) {

          max = array[i][j];

        }
        if (array[i][j] < min) {
          min = array[i][j];

        }
        suma = suma + array[i][j];
        System.out.print(array[i][j] + " ");

      }
      double media = (double) suma / ASIGNATURAS;
      System.out.println(" La nota minima de este alulmno es de " + min);
      System.out.println(" \tLa nota maxima de este alumno es de " + max);
      System.out.print(" la nota media de este alumno es " + media);

      System.out.println();

      n++;

    }

  }

}
