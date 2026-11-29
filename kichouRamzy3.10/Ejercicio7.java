import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce un numero ");
        int p = teclado.nextInt();
        System.out.println("introduce el segundo numero");
        int q = teclado.nextInt();
        int distancia = Math.abs(p - q) + 1;
        int array[] = new int[distancia];
        if (p > q) {

            for (int i = 0; i < array.length; i++) {
                array[i] = q++;

                System.out.println(array[i]);

            }
        } else {

            for (int i = 0; i < array.length; i++) {
                array[i] = p++;

                System.out.println(array[i]);
            }

        }
    }
}
