/**
 * Ejercicio3
 */
import java.util.Scanner;
public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("introduce tu nombre");
        String nombre = teclado.nextLine();
        System.out.println("intrdoce tu primer apellido");
        String apellido = teclado.nextLine();
        System.out.println("introduce tu segundo apellido");
        String apellido2 = teclado.nextLine();

        for(int i = 0; i < 3; i++){
            System.out.print(nombre.charAt(i));
        }

        for(int i = 0; i < 3; i++){
            System.out.print(apellido.charAt(i));
        }


        for(int i = 0; i < 3; i++){
            System.out.print(apellido2.charAt(i));
        }
       
        
    }
}