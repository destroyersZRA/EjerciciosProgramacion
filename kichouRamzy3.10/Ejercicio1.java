
/**
 * Ejercicio1
 */
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[10];
        int pedirNumeros;

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("introduce un numero");
            pedirNumeros = teclado.nextInt();
            numeros[i] = pedirNumeros;

        }
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i]);

        }

    }
}