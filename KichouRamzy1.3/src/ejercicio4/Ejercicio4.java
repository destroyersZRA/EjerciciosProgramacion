package ejercicio4;
import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		double numero = teclado.nextDouble();
		
		System.out.println(Math.ceil(numero));//redondea hacia arriba
		System.out.println(Math.floor(numero));//redonde hacia abajo
		System.out.println(Math.round(numero));//redonde al numero entero mas cercano
		teclado.close();
		

	}

}
