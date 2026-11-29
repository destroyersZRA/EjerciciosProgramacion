package Ejercicio2;
import java.util.Scanner;//importo la clase Scanner para poder pedirle datos al usuario mediante el teclado

public class Ejercicio2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		System.out.println("Introduce el nombre del equipo");
		
		String nombreEquipo = teclado.nextLine();
		
		System.out.println("Cual es el año de fundacion del equipo");
		
		short añoFundacion = teclado.nextShort();
		
		teclado.nextLine();
		
		
		System.out.println("cual es el nombre del estadio");
		
		String nombreEstadio = teclado.nextLine();
		
		
		
		
		System.out.println("Cual es el nombre del capitán");
		
		String nombreCapitan = teclado.nextLine();
		
		teclado.close();
		
		System.out.println("**********************************************************************************************");
		
		System.out.println("******* Nombre del Equipo: " + nombreEquipo + " ***********************************************");
		
		System.out.println("******* Fundado en: " + añoFundacion + " ****************************************************************");
		
		System.out.println("******* Estadio: " + nombreEstadio + " ******************************************************************");
		
		System.out.println("******* Capitán: " + nombreCapitan + " *************************************************************");
		
	}

}
