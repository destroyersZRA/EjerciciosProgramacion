
/**
 * ejercicio17
 */
import java.util.Arrays;

public class ejercicio16 {

  public static void main(String[] args) {
    int[] array = new int[55];
    int inicio = 0;

    for (int i = 1; i <= 10; i++) {

      Arrays.fill(array, inicio, inicio + i, i);
      inicio = inicio + i;

    }

    for (int k = 0; k < array.length; k++) {

      System.out.println(array[k]);

    }

  }
}
