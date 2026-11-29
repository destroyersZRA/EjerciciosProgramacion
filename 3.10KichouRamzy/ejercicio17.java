/**
 * ejercicio17
 */
import java.util.Scanner;
public class ejercicio17 {

  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
  int[] array1 = new int[10];
  int[] array2 = new int[10];
    for(int i = 0; i < array1.length; i++){
      System.out.println("introduce un valor para el array1");
      int respuesta = teclado.nextInt();
      array1[i] = respuesta;
        


    }
    

for(int i = 0; i < array2.length; i++){

System.out.println("introduce un valor para el array2");
      int respuesta = teclado.nextInt();
      array2[i] = respuesta;




    }
boolean iguales = true;

    for(int i = 0; i < array1.length && iguales;i++){
    if(array1[i] != array2[i]){
        iguales = false;


      

      }



    }
    if(iguales){

      System.out.println("los arrays son iguales ");
    }else{

      System.out.println("estoys arrays no son iguales");
    }
    
    

  }
}
