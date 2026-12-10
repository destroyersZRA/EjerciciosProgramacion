package EjerciciosRepasoProgramacion;

/**
 * Ejercicio17
 */
import java.util.Scanner;

public class Ejercicio17 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce un numero y te digo la suma de sus cifras");
    int numero = teclado.nextInt();
    int auxiliar = numero;
    int suma = 0;
    if (auxiliar < 0) {

      auxiliar = auxiliar * -1;
    }
    while (auxiliar > 0) {
      int ultimacifra = auxiliar % 10; //1357 --> 7 --> 135 --> 5 -> 13 --> 3
      suma = suma + ultimacifra;
      auxiliar = auxiliar / 10;

    }
    System.out.println("la suma de las cifras de " + numero + " son igual a " + suma);
    teclado.close();

  }
} // 354  |_10__
//-350    35   <-- Cociente (resultado de 354 / 10)
//----
//   4         <-- Resto    (resultado de 354 % 10)
