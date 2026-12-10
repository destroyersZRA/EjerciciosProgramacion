public class Calificaciones2 {
  public static void main(String[] args) {
    String[] alumnos = { "jose", "miguel", "juan", "Pedro", "maria", "irene", "carmen", "gracia" };
    String[] materias = { "lengua", "ingles", "fisica", "musica" };
    int[][] notas = new int[alumnos.length][materias.length];
    rellenarNotas(notas);
    for (int i = 0; i < alumnos.length; i++) {
      for (int j = 0; j < materias.length; j++) {
        System.out.print(" " + notas[i][j]);
      }
      System.out.println();

    }
  }

  public static void rellenarNotas(int[][] notas) {
    for (int i = 0; i < notas.length; i++) {
      for (int j = 0; j < notas[i].length; j++) {
        notas[i][j] = (int) (Math.random() * 10 + 1);
      }
    }
  }

  public static double[] notaMediaAlumno(int[][] notas) {
    double[] notaMediaAlumno = new double[notas.length];
    for (int i = 0; i < notas.length; i++) {
      double suma = 0;
      for (int j = 0; j < notas[i].length; j++) {
        suma = suma + notas[i][j];
      }
      double media = suma / notas[i].length;
      notaMediaAlumno[i] = media;

    }
    return notaMediaAlumno;
  }

  public static double[] notaMediaMateria(int[][] notas) {

    double[] notaMediaMateria = new double[notas[0].length];
    for (int j = 0; j < notas[0].length; j++) {
      double suma = 0;
      for (int i = 0; i < notas.length; i++) {
        suma = suma + notas[i][j];
      }
      double media = suma / notas.length;
      notaMediaMateria[j] = media;
    }
    return notaMediaMateria;

  }

  public static String notaMediaAlumnoBaja(double[] notaMediaAlumno, String[] alumnos) {
    String alumno = alumnos[0];
    double min = notaMediaAlumno[0];
    for (int i = 0; i < notaMediaAlumno.length; i++) {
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
