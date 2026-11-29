package ejercicio2;


import java.util.Scanner;

public class Ejercicio2 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.println("Cual es tu nombre?"); /*LE PEDIMOS LOS DATOS NECESARIOS AL USUARIO */
        String nombre = teclado.nextLine();

        System.out.println("Cual es tu Apellido?");
        String apellido = teclado.nextLine();

        System.out.println("Cual es tu edad?");
        byte edad = teclado.nextByte();

        System.out.println("Cual es tu salario deseado?");
        float salario = teclado.nextFloat(); //esto podria ser un int perfectamente, la verdad he puesto float por si quiere llegar a poner decimales.

        if (salario > 30000 || edad > 45) { //if statement para decir que si pide mas de 30k o si tiene mas de 45 será rechazado
            System.out.println("Lo sentimos pero no cumple nuestro perfil :(");
            
        }
        else { //ahora si no cumple con alguna de las anteriores restricciones le pedimos los datos
            System.out.println("Cuantos años de experiencia tienes?");
            byte experiencia = teclado.nextByte();
            System.out.println("en cuantos proeyctos has estado anteriormente?");
            byte proyectos = teclado.nextByte();
            if (experiencia > 2 && proyectos > 3) { //dentro de este else si tiene mas de 2 años de experiencia y tiene mas de 3 proyectos hechos se le contrata, si no, entonces le diriamos que no cumple con nuestro perfil.
                salario = 25000;
                System.out.println("Enhorabuena ha sido contratado: " + " su salario es de " + " " + salario);
                
            }else if (experiencia > 5 || proyectos > 5) {
                salario = 30000;
                System.out.println("Enhorabuena ha sido contratado: " + " su salario es de " + " " + salario);

                
                
            } 
            else{
                System.out.println("Lo sentimos " + nombre + " " + apellido +   " pero usted no cumple con nuestro perfil. :(");
            }   


        }





        teclado.close();
    }

	
}