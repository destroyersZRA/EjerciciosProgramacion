package objetos;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner teclado = new Scanner(System.in);
        // 1

        boolean interruptor = false;
        LocalDate tiempoAhora = LocalDate.now();

        int anoCumple = leerEnterovalido(teclado, "introduce el ano de tu cumpleanos", 1900, tiempoAhora.getYear());

        int mesCumple = leerEnterovalido(teclado, "introduce el mes de tu cumpleanos", 1, 12);

        int[] arrayDiaMeses = { 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };

        LocalDate objetoAuxiliar = LocalDate.of(anoCumple, 1, 1);
        if (objetoAuxiliar.isLeapYear()) {
            arrayDiaMeses[1] = 29;
        }

        int dia = 0;

        while (!interruptor) {
            System.out.println("introduce el dia de tu cumpleanos");
            dia = teclado.nextInt();
            int auxiliar = 0;

            for (int i = 0; i < arrayDiaMeses.length; i++) {
                if (i == (mesCumple - 1)) {
                    auxiliar = arrayDiaMeses[i];
                }
            }

            if (auxiliar == dia) {
                interruptor = true;
            } else {
                System.out.println("este dia no corresponde al mes que has introducido");
            }

        }

    }

    public static int leerEnterovalido(Scanner teclado, String mensaje, int minimo, int maximo) {

        boolean interruptor = false;
        int numero = 0;
        while (!interruptor) {

            try {
                System.out.println(mensaje);
                numero = teclado.nextInt();

                if (numero < minimo || numero > maximo) {
                    System.out.printf("el numero debe estar entre %d y %d%n", minimo, maximo);

                } else {
                    interruptor = true;

                }
            } catch (InputMismatchException excepcion1) {
                System.out.println("error: " + excepcion1.getMessage());
                teclado.nextLine();
            }
        }
        return numero;

    }

}
