package objetos;

import java.time.DateTimeException;
import java.time.LocalTime;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.time.temporal.ChronoUnit;
import java.time.temporal.UnsupportedTemporalTypeException;

/**
 * Ejercicio3
 */
public class Ejercicio3 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    // 1
    LocalTime inicioClases = LocalTime.of(8, 0);
    // 2.1
    boolean horaValida = false;
    int hora = -1;
    while (!horaValida) {
      try {
        System.out.printf("introduce una hora: (entre 0 y 23)");
        hora = teclado.nextInt();

        if (hora >= 0 && hora <= 23) {
          horaValida = true;
        } else {
          System.out.println("hora fuera de rango");

        }

      } catch (InputMismatchException excepcion1) {
        System.out.println("error: " + excepcion1.getMessage());

        teclado.nextLine();
      }

    }

    boolean minutoValido = false;

    int minuto = -1;
    while (!minutoValido) {
      try {
        System.out.printf("introduce un minuto: (entre 0 y 59 )");
        minuto = teclado.nextInt();

        if (minuto >= 0 && minuto <= 59) {
          minutoValido = true;
        } else {
          System.out.println("minuto fuera de rango");

        }

      } catch (InputMismatchException excepcion2) {
        System.out.println("error: " + excepcion2.getMessage());

        teclado.nextLine();
      }

    }
    // 3
    LocalTime horaMinutoValidos = LocalTime.of(hora, minuto);
    LocalTime clasesFinalizadas = LocalTime.of(14, 0);
    
    // 4
    try {
    if(horaMinutoValidos.isBefore(inicioClases)) {
    	long minutos = horaMinutoValidos.until(inicioClases, ChronoUnit.MINUTES);
    	System.out.printf("aun no han comenzado las clases, faltan %d minutos", minutos);
    }else if(horaMinutoValidos.isBefore(inicioClases.plusHours(2))) {
    	System.out.println("Estamos en programacion");
    }else if(horaMinutoValidos.isBefore(inicioClases.plusHours(4))) {
    	System.out.println("Estamos en sistemas informaticos");
    }else if(horaMinutoValidos.isBefore(inicioClases.plusHours(6))) {
    	System.out.println("estamos en entornos de desarrollo");
    }else {
    	long minutosDespuesClase = clasesFinalizadas.until(horaMinutoValidos, ChronoUnit.MINUTES);
    	System.out.printf("ya se han finalizado las clases, han pasado %d minutos desde que las clases terminaron", minutosDespuesClase);
    }
    }catch(NullPointerException excepcion3){
    	System.out.println("error: " + excepcion3.getMessage());
    }catch(DateTimeException excepcion4) {
    	System.out.println("error: " + excepcion4.getMessage());
    }catch(ArithmeticException excepcion5) {
    	System.out.println("error: " + excepcion5.getMessage());
    }
    //5 
    System.out.println();
    System.out.println(horaMinutoValidos);
    
    
    
    

  }
}
