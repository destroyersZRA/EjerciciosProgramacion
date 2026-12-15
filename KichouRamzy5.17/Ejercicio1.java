package objetos;
import libtarea3.Dado;
public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int puntosMaximos = 30 + (int) (Math.random() * 31);
		Dado jugador1 = new Dado(6);
		Dado jugador2 = new Dado(6);
		Dado jugador3 = new Dado(6);
		int puntosAcumulados = 0;
		System.out.println("LANZAMIENTO DE DADOS");
		System.out.println("-------------------------------------------------------");
		System.out.printf("los puntos maximos a los cual hay que llegar es %d %n",puntosMaximos);
		byte lanzamientoJugador1 = 0;
		byte lanzamientoJugador2 = 0;
		byte lanzamientoJugador3 = 0;
		int contador = 1;
		System.out.printf("\t\t DADO1 \t DADO2 \t DADO3 %n");
		while(puntosAcumulados < puntosMaximos) {
			lanzamientoJugador1 = jugador1.lanzar();
			lanzamientoJugador2 = jugador2.lanzar();
			lanzamientoJugador3 = jugador3.lanzar();
			puntosAcumulados = puntosAcumulados + lanzamientoJugador1 + lanzamientoJugador2 + lanzamientoJugador3;
		
			System.out.printf("lanzamiento n %d: %d \t %d \t %d",contador,lanzamientoJugador1,lanzamientoJugador2,lanzamientoJugador3);
			System.out.println();
			System.out.println();
			contador++;
			
		}
		
		System.out.printf("juego terminado.la suma de los lanzamientos es de %d %n",puntosAcumulados);
		
		
		
		long puntuacionHistoricaJugador1 = jugador1.getSumaPuntuacionHistorica();
		long puntuacionHistoricaJugador2 = jugador2.getSumaPuntuacionHistorica();
		long puntuacionHistoricaJugador3 = jugador3.getSumaPuntuacionHistorica();
		
		long[] puntuacionesHistoricasJugadores = {puntuacionHistoricaJugador1, puntuacionHistoricaJugador2, puntuacionHistoricaJugador3};
		long masGrande = puntuacionesHistoricasJugadores[0];
		int masGrandePosicion = 0;
		
		for(int i = 0; i < puntuacionesHistoricasJugadores.length;i++) {
			
			if(puntuacionesHistoricasJugadores[i] > masGrande) {
				masGrande = puntuacionesHistoricasJugadores[i];
				masGrandePosicion = i;
			}
		}
		Dado[] jugadores = {jugador1,jugador2,jugador3};
		byte[] ultimosLanzamientos = {lanzamientoJugador1,lanzamientoJugador2,lanzamientoJugador3};
		System.out.printf("el jugador que ha tenido la puntuacion mas grande es el jugador %d con %d puntos en el ultimo lanzamiento %n",masGrandePosicion + 1,ultimosLanzamientos[masGrandePosicion]);
		System.out.printf("el valor %d ha salido %d en todo el juego y se han realizado un total de %d lanzamientos %n",ultimosLanzamientos[masGrandePosicion],Dado.getNumeroVecesCaraGlobal(ultimosLanzamientos[masGrandePosicion]),Dado.getNumeroLanzamientosGlobal());
		System.out.println("todos los lanzamientos del dado "+ (masGrandePosicion+1) +": "+jugadores[masGrandePosicion].getSerieHistoricaLanzamientos());

		
	}
	
	

}
