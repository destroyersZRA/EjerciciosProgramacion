import java.util.Scanner;

public class Ejercicio5 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce las millas y te las cambio a kilometros");
    int respuesta = teclado.nextInt();
    double resultado = millas_a_kilometros(respuesta);
    System.out.println(resultado);
    teclado.close();

  }

  public static double millas_a_kilometros(int millas) {

    double kilometros = millas * 1.60934;
    return kilometros;

  }

}
