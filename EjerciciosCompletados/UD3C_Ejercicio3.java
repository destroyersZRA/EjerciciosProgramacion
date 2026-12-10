import java.util.Scanner;

public class UD3C_Ejercicio3 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Número de filas");
    int filas = teclado.nextInt();
    System.out.println("Número de columnas");
    int columnas = teclado.nextInt();
    int[][] matriz = new int[filas][columnas];

    for (int i = 0; i < filas; i++) {
      for (int j = 0; j < columnas; j++) {
        System.out.println("Valor de la posición " + i + ", " + j);
        matriz[i][j] = teclado.nextInt();
      }
    }

    int positivos = 0;
    int negativos = 0;
    int ceros = 0;
    for (int i = 0; i < matriz.length; i++) {
      for (int j = 0; j < matriz[i].length; j++) {
        if (matriz[i][j] > 0) {
          positivos++;
        } else if (matriz[i][j] < 0) {
          negativos++;
        } else {
          ceros++;
        }
      }
    }

    System.out.println("Mayores que cero: " + positivos);
    System.out.println("Menores que cero: " + negativos);
    System.out.println("Iguales a cero: " + ceros);

    teclado.close();
  }
}
