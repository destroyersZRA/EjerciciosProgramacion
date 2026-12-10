
    import java.util.Scanner;
    public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double numeros[] = new double[20];
        double pedirNumeros;
        double suma = 0;
        int contador = 0;
        for(int i = 0; i < numeros.length; i++){
            System.out.println("introduce un numero");
            pedirNumeros = teclado.nextDouble();
            numeros[i] = pedirNumeros;
        


        }

        for(int i = 0; i< numeros.length; i++){
    suma = suma + numeros[i]; 
    contador++;



        }
        double media = suma/contador;
        System.out.println(media);
        teclado.close();




    }
        

    }
