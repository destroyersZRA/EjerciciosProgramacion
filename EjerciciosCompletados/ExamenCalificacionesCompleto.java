import java.util.Arrays;

public class ExamenCalificacionesCompleto {
  public static void main(String[] args) {
    String[] alumnos = { "José", "Miguel", "Juan", "Pedro", "María", "Irene", "Carmen", "Gracia" };
    String[] materias = { "lengua", "inglés", "física", "música" };
    int[][] notas = new int[alumnos.length][materias.length];
    rellenarNotas(notas);
    double[] mediasAlumnos = notaMediaAlumno(notas);
    double[] mediasMaterias = notaMediaMateria(notas);
    System.out.println("Notas: " + Arrays.deepToString(notas));
    System.out.println("Media de cada alumno: " + Arrays.toString(mediasAlumnos));
    System.out.println("Media de cada materia: " + Arrays.toString(mediasMaterias));
    System.out.println("Alumno con media más baja: " + notaMediaAlumnoBaja(mediasAlumnos, alumnos));
    System.out.println("Primera materia con media inferior a 4: " + materiaInferiorCuatro(mediasMaterias, materias));
  }

  public static void rellenarNotas(int[][] notas) {
    for (int i = 0; i < notas.length; i++) {
      for (int j = 0; j < notas[i].length; j++) {
        notas[i][j] = (int) (Math.random() * 10 + 1);
      }
    }
  }

  public static double[] notaMediaAlumno(int[][] notas) {
    double[] medias = new double[notas.length];
    for (int i = 0; i < notas.length; i++) {
      double suma = 0;
      for (int j = 0; j < notas[i].length; j++) {
        suma = suma + notas[i][j];
      }
      medias[i] = suma / notas[i].length;
    }
    return medias;
  }

  public static double[] notaMediaMateria(int[][] notas) {
    double[] medias = new double[notas[0].length];
    for (int j = 0; j < notas[0].length; j++) {
      double suma = 0;
      for (int i = 0; i < notas.length; i++) {
        suma = suma + notas[i][j];
      }
      medias[j] = suma / notas.length;
    }
    return medias;
  }

  public static String notaMediaAlumnoBaja(double[] medias, String[] alumnos) {
    String alumno = alumnos[0];
    double min = medias[0];
    for (int i = 0; i < medias.length; i++) {
      if (medias[i] < min) {
        min = medias[i];
        alumno = alumnos[i];
      }
    }
    return alumno;
  }

  public static String materiaInferiorCuatro(double[] medias, String[] materias) {
    String materia = "ninguna";
    boolean encontrada = false;
    for (int i = 0; i < medias.length && !encontrada; i++) {
      if (medias[i] < 4) {
        materia = materias[i];
        encontrada = true;
      }
    }
    return materia;
  }
}
