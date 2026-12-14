import libtarea3.Dado;

public class Ejercicio2 {

  public static void main(String[] args) {

    // 1
    int numeroDadosCreados;
    // 1.1
    numeroDadosCreados = Dado.getNumeroDadosCreados();
    // 1.2
    long numeroLanzamientosTirados = Dado.getNumeroLanzamientosGlobal();
    // 1.3
    int numeroVecesCara1 = Dado.getNumeroVecesCaraGlobal(1);
    int numeroVecesCara2 = Dado.getNumeroVecesCaraGlobal(2);
    int numeroVecesCara3 = Dado.getNumeroVecesCaraGlobal(3);
    int numeroVecesCara4 = Dado.getNumeroVecesCaraGlobal(4);
    int numeroVecesDelUnoAlCuatro = numeroVecesCara1 + numeroVecesCara2 + numeroVecesCara3 + numeroVecesCara4;
    System.out.printf(
        "Numero total de dados creados: %d \nNumero total de lanzamientos: %d \nCantidad de veces que ha salido las caras con valor del 1 al 4: %d",
        numeroDadosCreados, numeroLanzamientosTirados, numeroVecesDelUnoAlCuatro);
    System.out.println("\n-------------------------------------");
    // 2
    Dado[] dados = new Dado[10];

    for (int i = 0; i < dados.length; i++) {
      try {
        Dado creacionDados = new Dado((int) (Math.random() * 9));

        dados[i] = creacionDados;
        for (int j = 0; j < creacionDados.getNumeroCaras(); j++) {
          creacionDados.lanzar();
        }
        System.out.printf("Historial de lanzamientos: %s%n",
            creacionDados.getSerieHistoricaLanzamientos());
        System.out.printf("Suma de los lanzamientos: %d%n",
            creacionDados.getSumaPuntuacionHistorica());
      } catch (IllegalArgumentException excepcion1) {
        System.out.printf("%nerror: %s%n", excepcion1.getMessage());
      }
    }
    // 3
    System.out.println("-------------------------------------");
    System.out.printf("Numero total de dados creados: %d%n"
        + "Numero total de lanzamientos: %d%n",
        Dado.getNumeroDadosCreados(),
        Dado.getNumeroLanzamientosGlobal());

  }

}
