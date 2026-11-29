/**
 * prueba
 */
public class prueba {

  public static void main(String[] args) {
    int contador = 1;

    int[][] matriz = new int[5][5];
    for (int i = 0; i < 5; i++) {

      for (int j = 0; j < 5; j++) {

        matriz[i][j] = contador;
        contador++;

      }

    }

    for (int i = 0; i < 5; i++) {

      for (int j = 0; j < 5; j++) {

        System.out.print(" " + matriz[i][j]);

      }
      System.out.println();

    }

  }
}
