package EjerciciosRepasoProgramacion;

/**
 * ejercicio9
 */
import java.util.Scanner;

public class ejercicio9 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    int numeros;
    System.out.println("introducer el primer numero");
    int a = teclado.nextInt();
    System.out.println("introducer el segundo numero");
    int b = teclado.nextInt();
    System.out.println("introducer el tercer numero");
    int c = teclado.nextInt();

    int max = 0;
    int mid = 0;
    int min = 0;
if (a > b && a > c && b > c) {
      max = a;
      mid = b;
      min = c;
      System.out.println("el numero mayor es " + a + " el mediano es " + b + "y el menor es " + c);

  
}else if (a > b && a > c && c > b) {
      max = a;
      mid = c;
      min = b;
System.out.println("el numero mayor es " + a + " el mediano es " + c + "y el menor es " + b);

  
} else if (b > a && b > c && a > c) {
      max = b;
      mid = a;
      min = c;
  System.out.println("el numero mayor es " + b + " el mediano es " + a + "y el menor es " + c);

} else if (b > c && b > a && c > a) {
      max = b;
      mid = c;
      min = a;
System.out.println("el numero mayor es " + b + " el mediano es " + c + "y el menor es " + a);

  
} else if(c > a && c >b && a > b){
      max = c;
      mid = a;
      min = b;
System.out.println("el numero mayor es " + c + " el mediano es " + a + "y el menor es " + b);



    } else {
System.out.println("el numero mayor es " + c + " el mediano es " + b + "y el menor es " + a);

    }





    teclado.close();
  }
}
