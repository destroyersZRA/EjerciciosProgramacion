import java.util.Scanner;
public class Ejercicio3 {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[10];
        int pedirNumeros;
        int max = 0;
        int min = 0;
        for(int i = 0; i < numeros.length; i++){
            System.out.println("Introduce un numero");
            pedirNumeros = teclado.nextInt();
            numeros[i] = pedirNumeros;
            if (i == 0) {
                max = numeros[i];
                min = numeros[i];
            } else{ 
               if (numeros[i] > max) {
                max = numeros[i];
                
            }

            if (numeros[i] < min) {
                min = numeros[i];
            }
}


        }
System.out.println("el numero mas pequeno que has introducido es el " + min);
System.out.println("el numero mas grande que has introducido es " + max);
teclado.close();

    }
}
