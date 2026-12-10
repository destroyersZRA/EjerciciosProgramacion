import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce el primer string");
        String frase1 = teclado.nextLine();
        frase1 = frase1.trim().toLowerCase().replaceAll("[ ,:;]", "");
        String auxiliar = "";
        char caracter;

        for (int i = frase1.length() - 1; i >= 0; i--) {
            caracter = frase1.charAt(i);
            auxiliar = auxiliar + caracter;
        }
        if (frase1.equals(auxiliar)) {
            System.out.println("es palindromo");

        } else {
            System.out.println("no es palindromo");
        }

    }
}
