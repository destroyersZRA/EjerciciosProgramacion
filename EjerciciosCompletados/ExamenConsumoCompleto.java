import java.util.Arrays;

public class ExamenConsumoCompleto {
  public static void main(String[] args) {
    String[] hora = { "0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17",
        "18", "19", "20", "21", "22", "23" };
    String[] dia = { "lunes", "martes", "miercoles", "jueves", "viernes", "sabado", "domingo" };
    int[][] consumoElectrico = new int[hora.length][dia.length];
    rellenar(consumoElectrico);
    String[] diasMinimos = consumoMinimo(consumoElectrico, dia);
    double[] mediasHora = mediaHora(consumoElectrico);
    for (int i = 0; i < hora.length; i++) {
      System.out.println("Hora " + hora[i] + ": " + Arrays.toString(consumoElectrico[i]));
    }
    for (int i = 0; i < hora.length; i++) {
      System.out.println("Hora " + hora[i] + " consumo mínimo: " + diasMinimos[i]);
    }
    System.out.println("Media por hora: " + Arrays.toString(mediasHora));
    System.out.println("Hora con media mínima: " + horaMin(mediasHora, hora));
    System.out.println("Consumo total de la semana: " + consumoTotal(consumoElectrico));
  }

  public static void rellenar(int[][] consumoElectrico) {
    for (int i = 0; i < consumoElectrico.length; i++) {
      for (int j = 0; j < consumoElectrico[i].length; j++) {
        consumoElectrico[i][j] = (int) (Math.random() * 40);
      }
    }
  }

  public static String[] consumoMinimo(int[][] consumoElectrico, String[] dia) {
    String[] diasMinimos = new String[consumoElectrico.length];
    for (int i = 0; i < consumoElectrico.length; i++) {
      int min = consumoElectrico[i][0];
      String diaMin = dia[0];
      for (int j = 0; j < consumoElectrico[i].length; j++) {
        if (consumoElectrico[i][j] < min) {
          min = consumoElectrico[i][j];
          diaMin = dia[j];
        }
      }
      diasMinimos[i] = diaMin;
    }
    return diasMinimos;
  }

  public static double[] mediaHora(int[][] consumoElectrico) {
    double[] medias = new double[consumoElectrico.length];
    for (int i = 0; i < consumoElectrico.length; i++) {
      double suma = 0;
      for (int j = 0; j < consumoElectrico[i].length; j++) {
        suma = suma + consumoElectrico[i][j];
      }
      medias[i] = suma / consumoElectrico[i].length;
    }
    return medias;
  }

  public static String horaMin(double[] medias, String[] hora) {
    double min = medias[0];
    String horaMinima = hora[0];
    for (int i = 0; i < medias.length; i++) {
      if (medias[i] < min) {
        min = medias[i];
        horaMinima = hora[i];
      }
    }
    return horaMinima;
  }

  public static int consumoTotal(int[][] consumoElectrico) {
    int suma = 0;
    for (int i = 0; i < consumoElectrico.length; i++) {
      for (int j = 0; j < consumoElectrico[i].length; j++) {
        suma = suma + consumoElectrico[i][j];
      }
    }
    return suma;
  }
}
