import java.util.Scanner;

public class UD3B_Ejercicio4 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce una frase");
    String frase = teclado.nextLine();

    int[] vocales = new int[5];
    for (int i = 0; i < frase.length(); i++) {
      char letra = frase.toLowerCase().charAt(i);
      switch (letra) {
        case 'a':
          vocales[0]++;
          break;
        case 'e':
          vocales[1]++;
          break;
        case 'i':
          vocales[2]++;
          break;
        case 'o':
          vocales[3]++;
          break;
        case 'u':
          vocales[4]++;
          break;
        default:
          break;
      }
    }

    System.out.println("Nº de A's: " + vocales[0]);
    System.out.println("Nº de E's: " + vocales[1]);
    System.out.println("Nº de I's: " + vocales[2]);
    System.out.println("Nº de O's: " + vocales[3]);
    System.out.println("Nº de U's: " + vocales[4]);

    teclado.close();
  }
}
