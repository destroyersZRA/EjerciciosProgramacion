package ejercicio5;

import java.util.Scanner; //importamos la clase Scanner que vamos a usar para pedirles datos al usuario
public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Cual es tu nombre?"); //pedimos los datos necesarios al usuario 
        String nombre = teclado.nextLine();
        System.out.println("Cual es tu apellido?");
        String apellido = teclado.nextLine();
        System.out.println("Cual es tu ciclo formativo?");
        String cicloFormativo = teclado.nextLine();
        System.out.println("Cual es tu nota?");
        byte nota = teclado.nextByte();


        if (nota < 5 && nota > 0) { // cadenas de if para cada situacion que nos describe el ejercicio
            System.out.println("Nombre: " + nombre + "\nApellidos: " + apellido + "\nCiclo Formativo: " + cicloFormativo + "\nNota Academica: " + nota + " (insuficiente)" );
            
        } else if (nota == 6) {
            System.out.println("Nombre: " + nombre + "\nApellidos: " + apellido + "\nCiclo Formativo: " + cicloFormativo + "\nNota Academica: " + nota + " (bien)" );
            
        } else if (nota < 8 && nota > 6) {
            System.out.println("Nombre: " + nombre + "\nApellidos: " + apellido + "\nCiclo Formativo: " + cicloFormativo + "\nNota Academica: " + nota + " (notable)" );

            
        } else if (nota > 8 && nota <= 10) {
            System.out.println("Nombre: " + nombre + "\nApellidos: " + apellido + "\nCiclo Formativo: " + cicloFormativo + "\nNota Academica: " + nota + " (Sobresaliente)" );
            
        } else{
            System.out.println("Introduce una nota valida");
        }






        teclado.close();


    }
}