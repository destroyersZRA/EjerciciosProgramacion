import java.util.Scanner;
public class Ejercicio2 {
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[10];
        int pedirNumeros;
        int suma = 0;
        for(int i = 0; i < numeros.length; i++ ){
            System.out.println("introduce un numero");
            pedirNumeros = teclado.nextInt();
            numeros[i] = pedirNumeros;
            suma = suma + numeros[i];

        }
        System.out.println("la suma de los diez numeros reales es " + suma);

    }
}
