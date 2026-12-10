package ejercicio4;
import java.util.Scanner;//importamos la clase Scanner que vamos a usar para pedir datos al usuario

public class Ejercicio4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner teclado = new Scanner(System.in);
		
		
		System.out.println("Cual es tu nombre"); //Pedimos los datos necesarios al usuario
		String nombre = teclado.nextLine();
		
		
		System.out.println("Cuales son tus apelldos");
		String apellidos = teclado.nextLine();
		
		System.out.println("Introduzca el importe gastado la primera semana");
		float importeGastado1 = teclado.nextFloat();
		
		
		System.out.println("Introduzca el importe gastado la segunda semana");
		float importeGastado2 = teclado.nextFloat();
		
		
		
		
		System.out.println("Introduzca el importe gastado la tercera semana");
		float importeGastado3 = teclado.nextFloat();
		
		
		System.out.println("Introduzca el importe gastado la cuarta semana");
		float importeGastado4 = teclado.nextFloat();
		
		float importeMedio = (importeGastado1 + importeGastado2 + importeGastado3 + importeGastado4) / 4; //se calcula el importe medio mediante la formula
		
		
		if (importeMedio >= 300) { //if statement para cuando el importe medio es mayor o igual que 300
			System.out.println("Nombre: " + nombre + " \nApellidos: " + apellidos);
			System.out.println("Importe Gastado1: " + importeGastado1 + " euros" + "\nImporte Gastado2: " + importeGastado2 + " euros" +  "\nImporte Gastado3: " + importeGastado3 + " euros" + "\nImporte Gastado4: " + importeGastado4 + " euros");
            System.out.println("Importe medio: " + importeMedio + " euros");
            System.out.println("FELICIDADES USTED HA OBTENIDO UN VELE DE DESCUENTO DE 50 euros");
			
		} else { //else para cuando no cumple las condiciones
            System.out.println("Nombre: " + nombre + " \nApellidos: " + apellidos);
			System.out.println("Importe Gastado1: " + importeGastado1 + "" + "\nImporte Gastado2: " + importeGastado2 + "\nImporte Gastado3: " + importeGastado3 + "\nImporte Gastado4: " + importeGastado4);
            System.out.println("Importe medio: " + importeMedio + " euros");
            System.out.println("Lo sentimos pero sus compras no han alcanzado los 300 euros este mes, no dispone de descuento");
        }
		
		
		teclado.close();
		
		

	}

}
