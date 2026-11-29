package ejercicio2;
import java.util.Scanner;

public class Ejercicio2 {
	
	public static void main(String[] args) {
		
	
	Scanner teclado = new Scanner(System.in);
	
	System.out.println("Este es un programa para pasar de euros a pesetas y vicebersa \ndime cuantos euros tienes:");
	int euros = teclado.nextInt();
	
	System.out.println("Dime cuantas pesetas tienes:");
	
	int pesetas = teclado.nextInt();
	
	double transformacionEuroPesetas = (double)euros * 166.386;
	
	double transformacionPesetasEuro = (double)pesetas / 166.386;
	
	
	System.out.println("tus euros transformados en pesetas son:" + transformacionEuroPesetas + "\nTus pesetas transformadas a euros son:" + transformacionPesetasEuro);
	
	teclado.close();
	
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
	
	
	
	

}
