/**
 * Examen
 */
public class Examen {

  public static void main(String[] args) {
    String[] hora = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17",
        "18", "19", "20", "21", "22", "23" };
    String[] dia = { "lunes", "martes", "miercoles", "jueves", "viernes", "sabado", "domingo" };
    int[][] consumoElectrico = new int[hora.length][dia.length];
    rellenar(consumoElectrico);
    String[] diasMinimos = consumoMinimo(consumoElectrico, dia);
    double[] mediaHora = mediaHora(consumoElectrico);
    String horaMinima = horaMin(mediaHora, hora);
    int total = consumoTotal(consumoElectrico);

    for (int i = 0; i < hora.length; i++) {
      System.out.println("Hora " + hora[i] + ": media " + mediaHora[i]
          + " | día con consumo mínimo: " + diasMinimos[i]);
    }
    System.out.println("Hora con la media más baja: " + horaMinima);
    System.out.println("Consumo total de la semana: " + total);
  }

  public static void rellenar(int[][] consumoElectrico) {
    for (int i = 0; i < consumoElectrico.length; i++) {

      for (int j = 0; j < consumoElectrico[i].length; j++) {
        consumoElectrico[i][j] = (int) (Math.random() * 40 + 1);

      }
    }
  }

  public static String[] consumoMinimo(int[][] consumoElectrico, String[] dia) {

    String[] consumoMinimo = new String[consumoElectrico.length];
    for (int i = 0; i < consumoElectrico.length; i++) {

      int min = consumoElectrico[i][0];
      String diaMin = dia[0];
      for (int j = 0; j < consumoElectrico[i].length; j++) {
        if (consumoElectrico[i][j] < min) {
          min = consumoElectrico[i][j];
          diaMin = dia[j];
        }
      }
      consumoMinimo[i] = diaMin;
    }
    return consumoMinimo;

  }

  // que hora tuvo el consumo minimo a lo largo de la semana
  public static double[] mediaHora(int[][] consumoElectrico) {
    double[] mediaHora = new double[consumoElectrico.length];
    for (int i = 0; i < consumoElectrico.length; i++) {
      double suma = 0;

      for (int j = 0; j < consumoElectrico[i].length; j++) {
        suma = suma + consumoElectrico[i][j];

      }
      double media = suma / consumoElectrico[i].length;
      mediaHora[i] = media;
    }
    return mediaHora;

  }

  public static String horaMin(double mediaHora[], String[] hora) {
    double min = mediaHora[0];
    String horaMinima = hora[0];
    for (int i = 0; i < mediaHora.length; i++) {

      if (mediaHora[i] < min) {
        min = mediaHora[i];
        horaMinima = hora[i];
      }
    }

    return horaMinima;
  }

  // consumo total de la semana
  public static int consumoTotal(int[][] consumoElectrico) {
    int suma = 0;
    for (int j = 0; j < consumoElectrico[0].length; j++) {

      for (int i = 0; i < consumoElectrico.length; i++) {
        suma = suma + consumoElectrico[i][j];

      }
    }
    return suma;

  }
}
