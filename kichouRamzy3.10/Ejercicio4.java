import java.util.Scanner;

public class Ejercicio4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numeros[] = new int[20];
        int pedirNumeros;
        int sumaPositivos = 0;
        int sumaNegativos = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Introduce un numero");
            pedirNumeros = teclado.nextInt();
            numeros[i] = pedirNumeros;
            if (numeros[i] > 0) {
                sumaPositivos = sumaPositivos + numeros[i];

            } else if (numeros[i] < 0) {
                sumaNegativos = sumaNegativos + numeros[i];

            } else {
                System.out.println(
                        "este numero es un 0 por lo que no vamso a contabilizarlo en la suma tanto de numeros negativo como de numeros postivos");
            }

        }

        System.out.println("la suma de los numeros positivos es " + sumaPositivos);
        System.out.println("la suma de los numeros negativos es " + sumaNegativos);
        teclado.close();

    }
}
