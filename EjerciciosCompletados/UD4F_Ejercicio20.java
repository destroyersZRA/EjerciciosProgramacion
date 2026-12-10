public class UD4F_Ejercicio20 {
  public static void main(String[] args) {
    for (int n = 1; n <= 10; n++) {
      tabla(n);
      System.out.println();
    }
  }

  public static void tabla(int n) {
    for (int i = 1; i <= 10; i++) {
      System.out.println(n + " x " + i + " = " + (n * i));
    }
  }
}
