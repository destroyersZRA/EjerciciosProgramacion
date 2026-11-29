import java.util.Scanner; // importamos el scanner para pedirle datos al usuario 

public class Ejercicio4 {
  public static void main(String[] args) {
    Scanner teclado = new Scanner(System.in);
    System.out.println("introduce valores positivos (0 rara salir)"); // le pedimos los valores postivos al usuario
    int numerosPositivos = teclado.nextInt();
    int suma = 0;// la variable suma que nos servira mas adelante para poder hacer la suma de los
                 // numeros introducidos
    int cantidad = 0;// la variable cantidad sera para poder contar las veces que mete un numero
                     // positivo
    while (numerosPositivos != 0) {// siempre que el numero introducido por el usuario sea mayor que 0 se
                                   // inicializara el bucle
      if (numerosPositivos > 0) {// ponemos la condicion de que sea mayor que 0 antes de hacer nada para que no
                                 // cuenten los numero negativos tambien
        suma = suma + numerosPositivos;// dentro del bucle hacemos que se sumen los numeros introducidos
        cantidad++;// hacemos que la cantidad incremente en uno para cada interacion del bucle para
                   // contar la cantidad de veces que el usuario introduce un numero mayor a 0
        System.out.println("introduce valores positivos (0 rara salir)");
        numerosPositivos = teclado.nextInt(); // volvemos a pedir dato al usuario
      } else { // este else sirve para que si mete un numero negativo le pidamos los datos otra
               // vez
        System.out.println("introduce un numero postivo");
        numerosPositivos = teclado.nextInt();
      }

    }
    if (cantidad > 0) { // aqui especificamos que la cantidad tiene que ser mayor que 0 o si no el
                        // usuario al introducir 0 al principio los calculos de la media nos darian
                        // error ya que no se puede dividiar entre 0
      double media = (double) suma / cantidad; // calculamos la media
      System.out.println("la cantidad de veces que has introducido algun numero es " + cantidad + " veces");// hacemos
                                                                                                            // print de
                                                                                                            // la
                                                                                                            // cantidad
                                                                                                            // y la
                                                                                                            // media
      System.out.println("la media es " + media);
      teclado.close();
    }

  }

}
