import java.util.Scanner;

public class UD4M_Ejercicio4 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.print("Edad: ");
    int edad = teclado.nextInt();
    System.out.print("Nota académica: ");
    double nota = teclado.nextDouble();
    System.out.print("Renta: ");
    double renta = teclado.nextDouble();
    System.out.print("Nivel de idioma requerido, verdadero o falso: ");
    boolean nivelIdioma = teclado.nextBoolean();
    System.out.println(accesoBecaUsa(edad, nota, renta, nivelIdioma));
    teclado.close();
  }

  public static String accesoBecaUsa(int edad, double nota, double renta, boolean nivelIdioma) {
    if (!nivelIdioma || edad > 30) {
      return "No apto";
    }
    if (nota > 9) {
      return "Apto";
    }
    if (nota < 5) {
      return "No Apto";
    }
    if (nota >= 6 && nota <= 8 && renta < 20000) {
      return "Apto";
    }
    return "No apto";
  }
}
