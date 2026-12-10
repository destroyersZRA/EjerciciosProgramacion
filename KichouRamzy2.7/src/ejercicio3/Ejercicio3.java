package ejercicio3;


/*
Autor Ramzy Kichou
dia: 07/10/2026
Ejercicio3
*/
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce un numero del 1 al 10"); // pedimos datos al usuario
        byte numero = teclado.nextByte();
        String resultado = switch (numero) { // creamos un switch con el valor que ha metido el usuario y luego para cada
                          // caso le asignamos el numero que ha puesto
            case 1, 2, 3, 4 -> "insuficiente";
            case 5 -> "Suficiente";
            case 6 -> "Bien";
            case 7, 8 -> "Notable";
            case 9, 10 -> "Sobresaliente";

            default -> "NOTA INVALIDA";
        };
        teclado.close();
        System.out.println(numero + " " + resultado);
    }

}