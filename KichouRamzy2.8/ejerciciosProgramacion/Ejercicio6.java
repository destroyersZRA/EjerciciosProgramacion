import java.util.Scanner;

public class Ejercicio6 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce un numero para poder mostrar su cuadrado");
        double numero = teclado.nextDouble();
        while (numero >= 0) {
            double numeroCuadrado = Math.pow(numero, 2);
            System.out.println("el cuadrado de " + numero + " es " + numeroCuadrado);
            System.out.println("Introduce un numero para poder mostrar su cuadrado");
            numero = teclado.nextDouble();

        }
        if (numero < 0) {
            System.out.println("al introducir un numero negativo se termina el programa");

        }
        teclado.close();

    }
}