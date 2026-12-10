/**
 * Examen2
 */
public class Examen2 {

  public static void main(String[] args) {
    String[] hora = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17",
        "18", "19", "20", "21", "22", "23" };
    String[] dias = { "lunes", "martes", "miercoles", "jueves", "viernes", "sabado", "domingo" };
    int[][] consumoElectrico = new int[hora.length][dias.length];
    rellenarConsumoElectrico(consumoElectrico);
  }

  public static void rellenarConsumoElectrico(int[][] consumoElectrico) {

    for (int i = 0; i < consumoElectrico.length; i++) {
      for (int j = 0; j < consumoElectrico[i].length; j++) {
        consumoElectrico[i][j] = (int) (Math.random() * 40 + 1);
      }

    }

  }

  public static String[] diaConsumoMinCadaHora(int[][] consumoElectrico, String[] dias) {
    String[] diaConsumoMinCadaHora = new String[consumoElectrico.length];

    for (int i = 0; i < consumoElectrico.length; i++) {
      int min = consumoElectrico[i][0];
      diaConsumoMinCadaHora[i] = dias[0];

      for (int j = 0; j < consumoElectrico[i].length; j++) {
        if (consumoElectrico[i][j] < min) {
          min = consumoElectrico[i][j];
          diaConsumoMinCadaHora[i] = dias[j];
        }
      }
    }

    return diaConsumoMinCadaHora;

  }
}
