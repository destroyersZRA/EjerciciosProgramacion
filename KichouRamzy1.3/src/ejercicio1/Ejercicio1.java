package ejercicio1;
import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner teclado = new Scanner(System.in);
		System.out.println("Cual es tu nombre");
		String nombre = teclado.nextLine();
		System.out.println("Cual es tu apellido");
		String apellidos = teclado.nextLine();
		System.out.println("Cual es tu fecha de nacimiento(en formato texto)");
		String nacimiento = teclado.nextLine();
		System.out.println("Cual es tu salario bruto");
		
		int salarioBruto = teclado.nextInt();
		System.out.println("Cuantos años llevas trabajados");
		byte annosTrabajados = teclado.nextByte();
		
		int resta = (salarioBruto*15)/100;
		int salarioNeto = salarioBruto - resta;
		
		int aumento = (salarioBruto * 2)/100;
		int aumentoTotal = salarioBruto + aumento;
		
		teclado.close();
		
		
		System.out.println("Estimado " + nombre +" "+ apellidos + " , su salario bruto es " + salarioBruto + "€ teniendo en \ncuenta un IRPF del 15% su salario neto es " + salarioNeto + "\nDebido a sus " + annosTrabajados + " años trabajando en la \nempresa su salario se incrementará en un 2% cada año. El aumento es de \n" + aumento + "€ y el salario total es " + aumentoTotal );
		


	}

}
