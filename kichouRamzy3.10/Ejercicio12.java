import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int array[] = new int[10];
        boolean interruptor = true;

        while (interruptor) {
            System.out.println("a. Mostrar Valores \nb. Introducir valor \nc. Salir");
            String respuesta = teclado.next();
            if (respuesta.equals("a")) {

                for (int i = 0; i < array.length; i++) {
                    System.out.println(array[i]);

                }

            }

            else if (respuesta.equals("b")) {

                System.out.println("introduce el valor v");
                int v = teclado.nextInt();

                System.out.println("introduce la posicion p ");
                int p = teclado.nextInt();

                array[p] = v;

            } else if (respuesta.equals("c")) {
                interruptor = false;
                break;

            } else {
                System.out.println("ese numero no me sirve");
            }

        }

    }
}
