import java.util.Scanner;

public class UD4F_Ejercicio10 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("Introduce el dia");
    int dia = teclado.nextInt();
    System.out.println("Introduce el mes");
    int mes = teclado.nextInt();
    System.out.println("Introduce el anio");
    int anio = teclado.nextInt();
    if (fechaCorrecta(dia, mes, anio)) {
      System.out.println("La fecha es correcta");
    } else {
      System.out.println("La fecha no es correcta");
    }
    teclado.close();
  }

  public static boolean fechaCorrecta(int dia, int mes, int anio) {
    if (anio <= 0 || mes < 1 || mes > 12) {
      return false;
    }
    int maxDias;
    if (mes == 2) {
      maxDias = 28;
    } else if (mes == 4 || mes == 6 || mes == 9 || mes == 11) {
      maxDias = 30;
    } else {
      maxDias = 31;
    }
    return dia >= 1 && dia <= maxDias;
  }
}
