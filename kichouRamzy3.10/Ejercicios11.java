public class Ejercicios11 {

    public static void main(String[] args) {
        int array1[] = new int[100];
        int array2[] = new int[100];
  

        for(int i = 0; i < array1.length; i++){ 
            array1[i] = i + 1;
        }

        int contador = 0;

        for(int i = 99; i >= 0; i--){

            array2[i] = array1[contador++];

        }
        
        for(int i = 0; i < array1.length; i++){

            System.out.println(array1[i]);
            
        }


         for(int i = 0; i < array2.length; i++){

            
            System.out.println(array2[i]);
        }


    }
}
