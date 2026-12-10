package EjerciciosRepasoProgramacion;

/**
 * ejercicio11
 */
public class ejercicio11 {

  public static void main(String[] args) {
    int sumaPar = 0;
    int sumaImpar = 0;
    for (int i = 100; i <= 200; i++) {
      if (i % 2 == 0) {

        sumaPar = sumaPar + i;
      } else {
        sumaImpar = sumaImpar + i;
      }

    }
    System.out.println("la suma de los numeros pares es " + sumaPar);
    System.out.println("la suma de los impares es " + sumaImpar);

  }
}
