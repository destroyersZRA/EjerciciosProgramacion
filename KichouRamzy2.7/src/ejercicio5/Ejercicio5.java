package ejercicio5;


/*
Autor: Ramzy kichou Seddiq
Ejercicio5 de la tanda 2.7

*/
import java.util.Scanner; //imprtamos el scaner para pedirle datos al usuario 

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduzca el valor1:"); // Le pedimos los valores al usuario
        double valor1 = teclado.nextDouble();

        System.out.println("Introduzca el valor2:");
        double valor2 = teclado.nextDouble();

        System.out.println(
                "Indique la operacion que quiere realizar(Inserte un numero): \n(1) suma \n (2)Resta \n(3)Multiplicacion \n(4)Division \n------------------");

        byte operacion = teclado.nextByte();

        if (operacion == 1) { // como son solo 5 casos he decidido hacer 4 sentencias IF para cada operacion y
                              // un else para cuando no introduce un valor correcto para hacer la operacion
            double suma = valor1 + valor2;
            System.out.println("Resultado: " + suma);

        } else if (operacion == 2) {
            double resta = valor1 - valor2;
            System.out.println("Resultado: " + resta);

        } else if (operacion == 3) {
            double multiplicacion = valor1 * valor2;
            System.out.println("Resultado: " + multiplicacion);

        } else if (operacion == 4) {

            double division = valor1 / valor2;
            System.out.println("Resultado: " + division);

        } else {
            System.out.println("Por favor introduce un numero correcto para seleccionar una operacion");
        }

        teclado.close(); // cerramos el teclado

    }

}