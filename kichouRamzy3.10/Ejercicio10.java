import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce el numero de alturas que quieres meter en el array");
        int n = teclado.nextInt();
        double array[] = new double[n];
        double max = 0;
        double min = 5;
        double suma = 0;
        int contadorMaxMedia = 0;
        int contadorMinMedia = 0;

        for (int i = 0; i < array.length; i++) {
            System.out.println("introduce la altura");
            double altura = teclado.nextDouble();
            array[i] = altura;

        }

        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
            if (array[i] < min) {
                min = array[i];

            }

            suma = suma + array[i];

        }
        double media = suma / n;

        for (int i = 0; i < array.length; i++) {
            if (array[i] > media) {
                contadorMaxMedia++;
            }

            if (array[i] < media) {

                contadorMinMedia++;
            }

        }

        System.out.println("la cantidad de personas que miden por encima de la media es de " + contadorMaxMedia);
        System.out.println("la cantidad de personas que estan por debajo de la media es de " + contadorMinMedia);
        System.out.println("la media de la altura es de " + media);
        System.out.println("la altura max es de " + max);
        System.out.println("la altura min es de " + min);

    }

}
