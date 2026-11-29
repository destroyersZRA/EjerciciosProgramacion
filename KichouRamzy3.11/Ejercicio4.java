import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        final int ALUMNO = 4;
        final int ASIGNATURAS = 5;
        int[][] array = new int[ALUMNO][ASIGNATURAS];
        int n = 1;
        int min = 20;
        int max = 0;

        for (int alumno = 0; alumno < ALUMNO; alumno++) {
            System.out.println("Alumno " + n);

            for (int materia = 0; materia < ASIGNATURAS; materia++) {

                System.out.println("introduce una nota: ");
                array[alumno][materia] = teclado.nextInt();

            }
            n++;

        }

        for (int alumno = 0; alumno < ALUMNO; alumno++) {
            System.out.print("Alumno" + n + ":");
            min = array[alumno][0];
            max = array[alumno][0];
            for (int materia = 0; materia < ASIGNATURAS; materia++) {

                System.out.print(array[alumno][materia] + " ");
                if (array[alumno][materia] > max) {
                    max = array[alumno][materia];

                } else if (array[alumno][materia] < min) {
                    min = array[alumno][materia];

                }

            }
            System.out.print(" la nota minima de este alumno es " + min + " ");
            System.out.println(" la nota maxima de este alumno es " + max + " ");
            System.out.println();
            n++;

        }

    }
}
