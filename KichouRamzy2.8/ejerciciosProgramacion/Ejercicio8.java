import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("cual es tu nombre?");
        String nombre = teclado.nextLine();
        System.out.println("cual es tu apellido?");
        String apellido = teclado.nextLine();
        System.out.println("cual es tu edad?");
        byte edad = teclado.nextByte();
        while (!(edad > 17) || !(edad < 45)) {
            System.out.println("Esa edad no es la correcta");
            System.out.println("Cual es tu edad?");
            edad = teclado.nextByte();
        }
        System.out.println("Dime el numero de rutas realizadas");
        short rutasRealizadas = teclado.nextShort();
        System.out.println("Dime la distancia de la ultima ruta realizada");
        float distanciaRuta = teclado.nextInt();

        int caminata;
        int distancia;
        int sumaDistancia = 0;
        int distanciaMax = 0;
        for (caminata = 1; caminata <= 5; caminata++) {

            System.out.println("Cual es la distancia:");
            distancia = teclado.nextInt();
            if (distancia > distanciaMax) {
                distanciaMax = distancia;

            }
            sumaDistancia = sumaDistancia + distancia;
            System.out.println("numero de participantes");
            short participantes = teclado.nextShort();
            teclado.nextLine();
            System.out.println("Cual es la ciudad");
            String ciudad = teclado.nextLine();

            System.out.println("registro ---> ciudad: " + ciudad + " distancia: " + distancia
                    + " numero de partipantes " + participantes);
        }

        double distanciaMedia = (double) sumaDistancia / 5;

    }
}
