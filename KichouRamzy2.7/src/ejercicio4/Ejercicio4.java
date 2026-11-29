package ejercicio4;

/*
Autor: Ramzy Kichou Seddiq
Ejercicio 4 de la tanda de ejercicios 2.7

*/
import java.util.Scanner;
public class Ejercicio4 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);       
        System.out.println("Introduce la nota de la primera asignatura");   //Le pedimos los datos de las 4 asignaturas
        double asignatura1 = teclado.nextDouble();

        System.out.println("Introduce la nota de la segunda asignatura");
        double asignatura2 = teclado.nextDouble();

        System.out.println("Introduce la nota de la tercera asignatura");
        double asignatura3 = teclado.nextDouble();

        System.out.println("Introduce la nota de la cuarta asignatura");
        double asignatura4 = teclado.nextDouble();

        double mediaAsignaturas = (asignatura1 + asignatura2 + asignatura3 + asignatura4) / 4; //calculamos la media de las asignaturas

        System.out.println("Tu nota media es de " + mediaAsignaturas);

        double mediaAsignaturasRedondeadaArriba = Math.ceil(mediaAsignaturas); //Nota media redondeada hacia arriba
        System.out.println("Tu nota media redondeada hacia arriba es " + mediaAsignaturasRedondeadaArriba);

        double mediaAsignaturasRedondeadaAbajo = Math.floor(mediaAsignaturas); // nota media redondeada hacia abajo
        System.out.println("Tu nota media redondeada hacia abajo es " + mediaAsignaturasRedondeadaAbajo);

        if (mediaAsignaturas > 8) { //si la nota media supera el 8, puede acceder a los estudios que deseaba
            System.out.println("FELICIDADES! Puedes acceder a los estudios que deseabas");
            
        } else if (mediaAsignaturas < 0 ){ //añadimos una condicion por si no ha metido los datos corectos, como por ejemplo numeros negativos  
            System.out.println("Tu media debe ser valida");
        } else{ //si no cumple ninguno de los otros dos casos eso significa que no tiene la nota media para poder acceder a los estudios desdeados

            System.out.println("Lo sentimos usted no tiene la nota media suficiente para poder acceder a los estudios");
        }

        teclado.close();
    }

    
}