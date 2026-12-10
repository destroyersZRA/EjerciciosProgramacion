/**
 * Calificaciones
 */
public class Calificaciones {

  public static void main(String[] args) {
    String[] alumnos = { "Jose", "Miguel", "juan", "Pedro", "Maria", "Irene", "Carmen", "Gracia" };
    String[] materias = { "lengua", "ingles", "fisica", "musica" };
    int[][] notas = new int[alumnos.length][materias.length];

    rellenarNotas(notas);
    double[] mediasAlumno = media(notas);
    double[] mediasMateria = mediaMateria(notas);
    String alumnoBajo = notaMediaAlumnoBaja(mediasAlumno, alumnos);
    String materiaBaja = materiaInferiorCuatro(mediasMateria, materias);

    for (int i = 0; i < alumnos.length; i++) {
      System.out.print(alumnos[i] + ": ");
      for (int j = 0; j < materias.length; j++) {
        System.out.print(notas[i][j] + " ");
      }
      System.out.println("| media " + mediasAlumno[i]);
    }

    for (int j = 0; j < materias.length; j++) {
      System.out.println("Media de " + materias[j] + ": " + mediasMateria[j]);
    }

    System.out.println("Alumno con la media más baja: " + alumnoBajo);
    System.out.println("Primera materia con media inferior a 4: " + materiaBaja);
  }

  public static void rellenarNotas(int[][] notas) {
    for (int i = 0; i < notas.length; i++) {
      for (int j = 0; j < notas[i].length; j++) {
        notas[i][j] = (int) (Math.random() * 10 + 1);
      }
    }
  }

  public static double[] media(int[][] notas) {
    double[] media = new double[notas.length];
    for (int i = 0; i < notas.length; i++) {
      double suma = 0;
      for (int j = 0; j < notas[i].length; j++) {
        suma = suma + notas[i][j];
      }
      media[i] = suma / notas[i].length;
    }
    return media;
  }

  public static double[] mediaMateria(int[][] notas) {
    double[] mediaMateria = new double[notas[0].length];
    for (int j = 0; j < notas[0].length; j++) {
      double suma = 0;
      for (int i = 0; i < notas.length; i++) {
        suma = suma + notas[i][j];
      }
      mediaMateria[j] = suma / notas.length;
    }
    return mediaMateria;
  }

  public static String notaMediaAlumnoBaja(double[] notaMediaAlumno, String[] alumnos) {
    String alumno = alumnos[0];
    double min = notaMediaAlumno[0];
    for (int i = 1; i < notaMediaAlumno.length; i++) {
      if (notaMediaAlumno[i] < min) {
        min = notaMediaAlumno[i];
        alumno = alumnos[i];
      }
    }
    return alumno;
  }

  public static String materiaInferiorCuatro(double[] notaMediaMateria, String[] materias) {
    String materia = "ninguna";
    boolean encontrada = false;
    for (int i = 0; i < notaMediaMateria.length && !encontrada; i++) {
      if (notaMediaMateria[i] < 4) {
        materia = materias[i];
        encontrada = true;
      }
    }
    return materia;
  }
}
