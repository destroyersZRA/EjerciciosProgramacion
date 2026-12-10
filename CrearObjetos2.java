package objetos;

import libtarea3.Dado;

public class CrearObjetos2 {

	public static void main(String[] args) {
		
		//1
		int numeroDadosCreados;
		numeroDadosCreados = Dado.getNumeroDadosCreados();
		long numeroLanzamientosTirados = Dado.getNumeroLanzamientosGlobal();
		
		int numeroVecesCara1 = Dado.getNumeroVecesCaraGlobal(1);
		int numeroVecesCara2 = Dado.getNumeroVecesCaraGlobal(2);
		int numeroVecesCara3 = Dado.getNumeroVecesCaraGlobal(3);
		int numeroVecesCara4 = Dado.getNumeroVecesCaraGlobal(4);
		
		int numeroVecesDelUnoAlCuatro = numeroVecesCara1 + numeroVecesCara2 + numeroVecesCara3 + numeroVecesCara4;
		
		System.out.printf("Numero total de dados creados: %d \nNumero total de lanzamientos: %d \nCantidad de veces que ha salido las caras con valor del 1 al 4: %d", numeroDadosCreados,numeroLanzamientosTirados,numeroVecesDelUnoAlCuatro);
		
		System.out.println("\n-------------------------------------");
		
		
		Dado[] dados = new Dado[10];
		
		for(int i = 0; i < dados.length; i++) {
			try {
			Dado creacionDados = new Dado((int)(Math.random() * 9));
			
			dados[i] = creacionDados;
			}
			catch(IllegalArgumentException excepcion1) {
			System.out.println("\nerror: " + excepcion1.getMessage());
			}
		}
		
	}

}
