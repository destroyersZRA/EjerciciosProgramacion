public class Ejercicio3 {
  public static void main(String[] args) {
    int contador = 100; // esta vez ponemos el contador para que empieze en 100
    do {
      System.out.println(contador); // le decimos al programa qur nos haga un print
      contador--; // esta vez el contado en vez de incremente le decimos que decremente en uno
                  // cada vez que se itera el bucle
    } while (contador >= 1); // el bucle se repetira mientras que la variable contador sea mayor o igual que
                             // uno
  }
}
