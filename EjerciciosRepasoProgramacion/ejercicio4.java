package EjerciciosRepasoProgramacion;

import java.util.Scanner;

public class ejercicio4 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("dime cuantas horas has trabajado esta semana");
    int horasTrabajadas = teclado.nextInt();
    int contador = 1;
    int sumaDinero = 0;
    int horas = 12;
    int horasExtras = 16;
    if (horasTrabajadas == 0) {
      System.out.println("lo siento no has trabajado lo suficiente para ser pagado ");

    } else{
    while (contador <= horasTrabajadas) {
      if (contador <= 40) {
        sumaDinero = sumaDinero + horas;

      }
      if (contador > 40) {
        sumaDinero = sumaDinero + horasExtras;

      }

      contador++;
      }
    }
    System.out.println("la cantidad que te deben pagar esta semana es de " + sumaDinero);
    teclado.close();

  }

}
