import java.util.Scanner;

public class ejercicio20 {
  public static void main(String[] args) {
    int[] array = new int[1000];
    int contador = 0;
    Scanner teclado = new Scanner(System.in);
    for (int i = 0; i < array.length; i++) {
      array[i] = (int) (Math.random() * 100);

    }
    System.out.println("introduce un valor de n");
    int n = teclado.nextInt();
    for (int i = 0; i < array.length; i++) {
      if (array[i] == n) {
        contador++;
      }

    }
    if (contador > 0) {
      System.out.println("el numero que has introducido si existe en el array");

    } else {
      System.out.println("este numero no aparece en el array");
    }
    System.out.println("el numero que has itnroducido aparece " + contador + " numero de veces ");

  }

}
