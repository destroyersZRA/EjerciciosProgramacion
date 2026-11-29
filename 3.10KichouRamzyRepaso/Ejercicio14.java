/**
 * Ejercicio14
 */
public class Ejercicio14 {

  public static void main(String[] args) {
    int[] array = new int[55];
    int posicion = 0;
    for (int i = 1; i <= 10; i++) {


      for (int j = 0; j < i; j++) {
        array[posicion] = i;
        posicion++;

      }

    }


    for(int i = 0; i < array.length; i++){

      System.out.println(array[i]);

    }

  }
}
