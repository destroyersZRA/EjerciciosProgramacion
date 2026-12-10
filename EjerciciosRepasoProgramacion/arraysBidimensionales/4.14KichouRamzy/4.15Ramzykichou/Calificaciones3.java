public class Calificaciones3 {
  public static void main(String[] args) {
    String[] alumnos = { "jose", "miguel", "juan", "pedro", "maria", "irene", "carmen", "gracia" };
    String[] materias = { "lengua", "ingles", "fisica", "musica" };
    int[][] notas = new int[alumnos.length][materias.length];
    rellenarNotas(notas);
    

  }

  public static void rellenarNotas(int[][] notas) {
    for (int i = 0; i < notas.length; i++) {

      for (int j = 0; j < notas[i].length; j++) {
        notas[i][j] = (int) (Math.random() * 10 + 1);

      }

    }
  }

  public static double[] notaMediaAlumno(int[][] notas){
    double[] notaMediaAlumno =  new double[notas.length];
    for(int i = 0; i < notas.length; i++){
      double suma = 0;
      for(int j = 0; j < notas[i].length;j++){
        suma = suma + notas[i][j];

      }
      double media = suma/notas[i].length;

    notaMediaAlumno[i] = media;
    }

      return notaMediaAlumno;

  }

  public static double[] notaMediaMateria(int[][] notas){
  double[] notaMediaMateria = new double[notas[0].length];

  for(int j = 0; j < notas[0].length; j++){
  double suma = 0;
      for(int i = 0; i < notas.length; i++){
        suma = suma + notas[i][j];
      }
      double media = suma/notas.length;
      notaMediaMateria[j] = media; 

    }
    return notaMediaMateria;



  }

}
