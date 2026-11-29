import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double array[] = new double[100];
        for (int i = 0; i < array.length; i++) {
            double random = Math.random();
            array[i] = random;
            System.out.println(array[i]);

        }

        System.out.println("introduce un valor real");
        double numero = teclado.nextDouble();

        int contador = 0;

        for (int i = 0; i < array.length; i++) {

            if (numero <= array[i]) {
                contador++;

            }

        }
        System.out.println(contador);

    }
}
