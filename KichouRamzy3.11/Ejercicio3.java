import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce n");
        int n = teclado.nextInt();
        System.out.println("introduce m");
        int m = teclado.nextInt();

        int[][] array = new int[n][m];
        int contadorMayor = 0;
        int contadorMenor = 0;
        int contadorCeros = 0;
        for (int i = 0; i < n; i++) {
            

            for (int j = 0; j < m; j++) {
                System.out.println("introduce los valores");
               int valores = teclado.nextInt();
                array[i][j] = valores;
                if (array[i][j] > 0) {
                    contadorMayor++;
                    
                } else if (array[i][j] < 0) {
                    contadorMenor++;
                    
                } else {
                    contadorCeros++;
                }
                

            }
            System.out.println();

        }

        for(int i = 0; i < n; i++){

                for(int j = 0; j < m; j++){



                    System.out.print(array[i][j] + " ");
                }
                    System.out.println();
        }
        
            System.out.println("has introducido esta cantidad de cero: " + contadorCeros);
            System.out.println("has introducido estos numeros mayores que cero: " + contadorMayor);
            System.out.println("has introducido esta cantidad de numeros menor que cero: " + contadorMenor);
            teclado.close();
    }
}
