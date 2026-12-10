package ejercicio1;
import java.util.Scanner;//importamos la clase scanner que vamos a usar
public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("introduce el primer numero");//pedimos numero mediante la clase Scanner
		int numero1 = teclado.nextInt();
		System.out.println("Introduce el segundo numero");//pedimos numero mediante la clase Scanner
		int numero2 = teclado.nextInt();
		
		if (numero1 > numero2) {   //creamos dos ifs para las dos situaciones y un else para la tercera situacion
			System.out.println("el primer numero es mas grande que el segundo numero");
			
		} else if (numero1 < numero2) {
			System.out.println("el primer numero es mas pequeño que el segundo numero");
			
		} else {
			System.out.println("Los dos numeros son iguales");

		}
		
		teclado.close();
		
		
		
		

	}

}
