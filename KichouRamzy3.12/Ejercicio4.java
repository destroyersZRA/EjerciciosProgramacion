import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce una frase");
        String frase = teclado.nextLine().toLowerCase();
        int contadorA = 0;
        int contadorE = 0;
        int contadorI = 0;
        int contadorO = 0;
        int contadorU = 0;

        for (int i = 0; i < frase.length(); i++) {

            if (frase.charAt(i) == 'a') {
                contadorA++;
            }

            else if (frase.charAt(i) == 'e') {
                contadorE++;
            }

            else if (frase.charAt(i) == 'i') {
                contadorI++;
            }

            else if (frase.charAt(i) == 'o') {
                contadorO++;
            }

            else if (frase.charAt(i) == 'i') {
                contadorU++;
            }

        }

        System.out.println("en la frase que has metido tiene un total de \nEstas letras A: " + contadorA
                + "\nEstas letras O: " + contadorO + "\nEstas letras E: " + contadorE + "\nEstas letras I: " + contadorI
                + "\nEstas letras U: " + contadorU);

        teclado.close();
    }

}
