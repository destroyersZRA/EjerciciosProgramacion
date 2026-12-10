public class Ejercicio2 {
    public static void main(String[] args) {
        int array[][] = new int[10][10];
        int multiplicacion = 1;
        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 10; j++) {

                array[i][j] = multiplicacion * (j + 1);

                System.out.print(array[i][j] + " ");

            }
            System.out.println();
            multiplicacion++;
        }
    }
}
