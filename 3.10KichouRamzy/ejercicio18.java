/**
 * ejercicio18
 */
public class ejercicio18 {

  public static void main(String[] args) {
    int[] array = new int[30];

    for (int i = 0; i < array.length; i++) {

      array[i] = (int) (Math.random() * 10);}

    for(int i = 0; i < array.length; i++){
      for (int j = 0; j < array.length - 1; j++) {

        if (array[j] > array[j + 1]) {
          int temporal = array[j];
          array[j] = array[j + 1];
          array[j + 1] = temporal;

        }
      }

      }

    
    for (int k = 0; k < array.length; k++) {

      System.out.println(array[k]);

    }
  }
}
