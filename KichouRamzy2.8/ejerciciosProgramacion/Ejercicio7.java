import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("esto es un juego para adivinar un numero entre 0 y 50, Introduce un numero");
        int adivina = teclado.nextInt();
        int numeroRandom = (int) (Math.random() * 51);
        while (adivina != numeroRandom) {
            if (adivina > numeroRandom) {
                System.out.println("Menor");
                adivina = teclado.nextInt();
            } else {
                System.out.println("Mayor");
                adivina = teclado.nextInt();
            }

        }
        if (adivina == numeroRandom) {
            System.out.println("FELICIDADES HAS ADIVINADO EL NUMERO");

        }
        teclado.close();
    }

}
