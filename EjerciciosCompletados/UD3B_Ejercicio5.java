import java.util.Scanner;

public class UD3B_Ejercicio5 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce una frase");
    String frase = teclado.nextLine().replace(" ", "").toLowerCase();

    boolean palindromo = true;
    int longitud = frase.length();
    for (int i = 0; i < longitud / 2; i++) {
      if (frase.charAt(i) != frase.charAt(longitud - 1 - i)) {
        palindromo = false;
      }
    }

    if (palindromo) {
      System.out.println("Es palíndromo");
    } else {
      System.out.println("No es palíndromo");
    }

    teclado.close();
  }
}
