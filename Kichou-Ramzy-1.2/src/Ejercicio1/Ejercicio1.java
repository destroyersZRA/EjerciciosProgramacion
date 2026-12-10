package Ejercicio1;
import java.util.Scanner;

public class Ejercicio1 {
	
	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in); //le asigno un nombre al escaner y lo igualo a un nuevo objeto Scanner para asignarla a System.in que es la entrada de datos por defecto de java
		
		System.out.println("Introduce tu nombre:"); //pedimos que nos introduzca el nombre 
		
		String nombre = teclado.nextLine(); //creo una variable de tipo String para luego asignarle el valor que ponga el usuario en el teclado 
		
		
		System.out.println("Introduce tus Apellidos:");
		
		String apellidos = teclado.nextLine();//creo una variable de tipo String para luego asignarle el valor que ponga el usuario en el teclado
		
		
		System.out.println("Introduce tu edad:");
		
	
		Byte edad = teclado.nextByte();//creo una variable de tipo byte para luego asignarle el valor que ponga el usuario en el teclado
		
		teclado.nextLine();
		
		System.out.println("Introduce tu direccion:");
		
		String direccion = teclado.nextLine();//creo una variable de tipo String para luego asignarle el valor que ponga el usuario en el teclado
		
		
		System.out.println("Introduce tu altura:");
		
		double altura = teclado.nextDouble();//creo una variable de tipo Double para luego asignarle el valor que ponga el usuario en el teclado
		
		
		System.out.println("Introduce tu peso");
		
		float peso = teclado.nextFloat(); //creo una variable de tipo float para luego asignarle el valor que ponga el usuario en el teclado
		teclado.close();
		
		System.out.println("Nombre: " + nombre);
		System.out.println("Apellidos: " + apellidos);
		System.out.println("Edad: " + edad);
		System.out.println("Direccion: " + direccion);
		System.out.println("Altura: " + altura);
		System.out.println("Peso " + peso);
		
		
		
	}

}
