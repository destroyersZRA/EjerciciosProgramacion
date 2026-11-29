package ejercicio3;
import java.util.Scanner;

public class Ejercicio3 {
	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Introduce el primer numero");
		int numero1 = teclado.nextInt();
		System.out.println("Introduce el segundo numero");
		int numero2 = teclado.nextInt();
		
		
		int variable1 = numero2;
		int variable2 = numero1;
		
		System.out.println(variable1 + " " + variable2);	
	}

}
