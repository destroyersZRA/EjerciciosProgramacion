package EjerciciosRepasoProgramacion;

/**
 * ejercicio14
 */
import java.util.Scanner;
public class ejercicio14 {

  public static void main(String[] args) {
    
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce un numero y te digo si es primo o no");
    int numero = teclado.nextInt();
    boolean esPrimo = false;
    boolean noEsPrimo = false;
    for(int i = 2; i < numero; i++){
    if(numero % i == 0){
        esPrimo = false




      }else{
        esPrimo = true;
      }




    }
    if(esPrimo){
      System.out.println("es primo");
    } else{
      System.out.println("no es primo");
    }







  }
}
