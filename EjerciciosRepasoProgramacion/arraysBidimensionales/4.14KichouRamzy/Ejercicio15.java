public class Ejercicio15 {
  public static void main(String[] args) {
    int[] array = new int[50];
    int numeros = 50;
    for (int i = 0; i < array.length; i++) {
      array[i] = numeros;
      numeros++;
    }
    int suma = suma(array);
    double media = media(array);

    System.out.println("la suma de este array es " + suma);
    System.out.println("la media de este array es " + media);

  }

  public static int suma(int[] array) {
    int suma = 0;
    for (int i = 0; i < array.length; i++) {

      suma = suma + array[i];

    }
    return suma;

  }

  public static double media(int[] array) {
    int suma = suma(array);
    double media = (double) suma / array.length;
    return media;

  }
}
