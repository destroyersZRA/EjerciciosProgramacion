import java.util.Scanner;
public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce un numero");
        int n = teclado.nextInt();
        int arrayn[] = new int[n];

        System.out.println("introduce un numero para mostrarlo en pantalla");
        int m = teclado.nextInt();
        for(int i = 0; i < arrayn.length; i++){
            arrayn[i] = m;  
            System.out.println(arrayn[i]);

        }

    }
    
}
