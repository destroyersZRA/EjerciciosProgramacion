package ejercicio5;
import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("introduzca el primer numero");
		int numero1 = teclado.nextInt();
		System.out.println("introduzca el segundo numero");
		int numero2 = teclado.nextInt();
		
		
		String mensaje;
		
		mensaje = (numero1 > numero2) ? "El numero1 es mas grande que el numero2" : "El numero2 es mas grande que el numero1";
		
		System.out.println(mensaje);
		
		System.out.println("el resultado de elevar el numero1 al numero2 es " + Math.pow(numero1, numero2));
		System.out.println("La raiz cuadrada del numero1 es " + Math.sqrt(numero1));
		
	double numero2Random = numero2 * Math.random();
	System.out.println("este es un numero random del numero 2 " + numero2Random);
		teclado.close();

	}

}
