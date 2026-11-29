package Ejercicio4;

public class Ejercicio4 {
	public enum Tamaños{PEQUEÑA, MEDIANA, GRANDE, EXTRAGRANDE}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Tamaños tamaño1 = Tamaños.PEQUEÑA;
		Tamaños tamaño2 = Tamaños.MEDIANA;
		Tamaños tamaño3 = Tamaños.GRANDE;
		Tamaños tamaño4 = Tamaños.EXTRAGRANDE;
		
		
		System.out.println("Esta camiseta es de tamaño " + tamaño1);
		System.out.println("Este pantalon es de tamaño " + tamaño2);
		System.out.println("Este sujetador es de tamaño " + tamaño3);
		System.out.println("Estos calcetines son de tamaño " + tamaño4);
		
	}

}
