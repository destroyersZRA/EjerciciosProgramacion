import java.util.Scanner;
public class Ejercicio13 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce n valores para el array");
        int n = teclado.nextInt();
        int array[] = new int[n];

        System.out.println("introduce cuanto valdra el primer valor del array");
        int v = teclado.nextInt();

        System.out.println("introduce el valor para los saltos");
        int I = teclado.nextInt();


        for(int i = 0; i < array.length; i++){

            array[i] = v;
            System.out.println(array[i]);
            v = v + I;


        }


      
    }

}
