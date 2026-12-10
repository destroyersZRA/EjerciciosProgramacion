/**
 * Ejercicio6
 */
public class Ejercicio6 {

  public static void main(String[] args) {

  }

  public static boolean auditoriaEmpresa(int SalarioJefe, int SalarioEncargado, int SalarioOficinistas,
      int numeroOficionistas, boolean proyectosTerminados, int presupuestoEmpresa) {
    boolean auditoriaEmpresa = true;
    if (proyectosTerminados == false) {
      System.out.println("no ha pasado la auditoria ya que no ha terminado los proyectos acordados");
      auditoriaEmpresa = false;
    } else {
      int sueldoTotal = SalarioJefe + SalarioEncargado + SalarioOficinistas * numeroOficionistas;
      if (sueldoTotal > 20000) {
        System.out.printf(
            "no ha pasado la audotoria ya que el gasto en personal es de %d y excede el limite mensual de 20000 euros",
            sueldoTotal);
        auditoriaEmpresa = false;
      } else if (sueldoTotal <= 20000) {
        if (presupuestoEmpresa > 100000) {
          System.out.printf(
              "no ha pasado la auditoria ya que el presupuesto asignado de %d excede el limite establecido de 100000 euros",
              presupuestoEmpresa);
          auditoriaEmpresa = false;
        } else {
          System.out.println("enhorabuena ha pasado la auditoria");
          auditoriaEmpresa = true;
        }
      }
    }

    return auditoriaEmpresa;
  }
}
