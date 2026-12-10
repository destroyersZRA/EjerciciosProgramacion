package EjerciciosRepasoProgramacion;

/**
 * ejercicio6
 */
import java.util.Scanner;

public class ejercicio6 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int contadorNegativos = 0;


    for (int i = 0; i < 100; i++) {
System.out.println("Introduce el número " + i + ":");
      int numero = teclado.nextInt();
    if (numero == 0) {
      System.out.println("no puedes introducir numeros nulos");

    }
      if (numero > 0) {

      } else if (numero < 0) {
        contadorNegativos++;
      }



    }
    if (contadorNegativos > 0) {

      System.out.println("he leido esta cantidad de numeros negativos " + contadorNegativos);

    } else {
      System.out.println("no he leido ningun numero negativo");
    }
    teclado.close();

  }
}
