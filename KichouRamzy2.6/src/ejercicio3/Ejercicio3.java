package ejercicio3;
import java.util.Scanner;//importamos la clase scanner que vamos a usar

public class Ejercicio3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		System.out.println("Cual es tu edad");//pedimos numero mediante la clase Scanner
		byte edad = teclado.nextByte();
		teclado.nextLine();
		if (edad < 18) { //if statement cuando la edad es menos de 18
			System.out.println("No tiene la edad requerida para realizar estos estudios");
			
		}else {
			System.out.println("Cual es tu nombre?:");
			String nombre = teclado.nextLine();
			System.out.println("Cuales son tus apellidos:");
			String apellidos = teclado.nextLine();
			
			System.out.println("Nombre: " + nombre + "\nApellidos: " + apellidos + "\nEdad: " + edad + "\nUsted ha sido admitido");
			
		}
		
		teclado.close();

	}

}
