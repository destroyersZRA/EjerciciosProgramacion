import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int array[] = new int[100];
        for (int i = 0; i < array.length; i++) {
            int random = (int) (Math.random() * 10 + 1);
            array[i] = random;
            System.out.println(array[i]);

        }

        System.out.println("introduce un valor n entre 1 y 10");
        int n = teclado.nextInt();
        boolean rango = true;
        while (rango) {
            if (n < 1 || n > 10) {
                System.out.println("introduce un valor entre 1 y 10");
                n = teclado.nextInt();

            } else {
                rango = false;
            }

        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] == n) {

                System.out.println("n esta en la posicion " + i);

            }

        }

    }
}
