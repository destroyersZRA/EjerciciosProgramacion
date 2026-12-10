package ejercicio2;
import java.util.Scanner;//importamos la clase scanner que vamos a usar

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		System.out.println("Cual es tu nombre?");//pedimos nombre mediante la clase Scanner
		int numero1 = teclado.nextInt();
		String nombre = teclado.nextLine();
		System.out.println("Cual es tu edad"); //pedimos numero mediante la clase Scanner
		byte edad = teclado.nextByte();
		System.out.println("Cual es tu nota academica");//pedimos numero mediante la clase Scanner
		float nota = teclado.nextFloat();
		
		if (edad >= 18 && nota > 7) { //if statement para una condicion determinada para que cumpla las dos condiciones
			System.out.println(nombre + " usted ha sido admitido en el curso, cumple las condiciones requeridas");
			
		}else {
			System.out.println(nombre + " lo sentimos, no ha sido admitido en el curso ya que no cumple los requisitos minimos");
		}
		teclado.close();
		
		
		
		
		

	}

}
