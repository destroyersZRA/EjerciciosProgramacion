/**
 * Ejercicio1
 */
public class Ejercicio1 {

    public static void main(String[] args) {
        int[][] array = new int[5][5];
        int contador = 1;

        for(int i = 0; i < 5; i++){

        for(int j = 0; j < 5; j++){
        array[i][j] = contador;
        contador++;
        System.out.print(array[i][j]+ " ");
       


        }
        System.out.println();
        

        }
       

       
        
    }
}