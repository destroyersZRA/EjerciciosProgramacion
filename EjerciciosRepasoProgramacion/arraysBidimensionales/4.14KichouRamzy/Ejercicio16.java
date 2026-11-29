/**
 * Ejercicio16
 */
import java.util.Scanner;
public class Ejercicio16 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("de que tamano quieres que sea el array");
    int tamano = teclado.nextInt();
    int[] array = new int[tamano];
    
    rellenarAleatorio(array);
    teclado.close();
    
  }
  public static void rellenarAleatorio(int[] array){
  
    for(int i = 0; i < array.length; i++){
    array[i] = (int) (Math.random() * 100);
    }

  }

}
