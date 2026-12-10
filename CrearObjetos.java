package objetos;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.zip.DataFormatException;

import libtarea3.CuentaBancaria;

public class CrearObjetos {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		
		//1
		CuentaBancaria cuentaPrivada;
		
		CuentaBancaria cuentaConjunta;
		
		CuentaBancaria cuentaFamiliar;
		
		//2
		try {
		String fechaNoValida = "2027-09-01";
		LocalDate fechaNovalida2 = LocalDate.parse(fechaNoValida);
		
		cuentaPrivada = new CuentaBancaria(0,fechaNovalida2);
		} catch(IllegalArgumentException excepcion1) {
			System.out.println("Error: " + excepcion1.getMessage());
		}
		//2.2
		
		try {
			double saldo = -200.00;
			cuentaPrivada = new CuentaBancaria(saldo);
		} catch(IllegalArgumentException excepcion2) {
			System.out.println("Error: " + excepcion2.getMessage());
			
		}
		//2.3
		try {
			LocalDate fechaNovalida3 = LocalDate.of(2021,7,1);
			cuentaPrivada = new CuentaBancaria(1000.00,fechaNovalida3,-200.00);
			System.out.println(cuentaPrivada);
			
			
		} catch(IllegalArgumentException excepcion3) {
		System.out.println("Error: " + excepcion3.getMessage());
		 cuentaPrivada = new CuentaBancaria();
		
		} catch(DateTimeException excepcion4) {
			 System.out.println("Error: " + excepcion4.getMessage());
			 cuentaPrivada = new CuentaBancaria();
		}
		//2.4
		
		try {
		LocalDate CuentaConjunta = LocalDate.of(2021,7, 1);
		cuentaConjunta = new CuentaBancaria(200.00,CuentaConjunta);
		} catch(IllegalArgumentException excepcion5) {
			System.out.println("Error: " + excepcion5.getMessage());
		}
		
		//2.5
		cuentaFamiliar = new CuentaBancaria();
		//3
		System.out.println(cuentaPrivada);
		long id = cuentaPrivada.getId();
		System.out.println(id);
		
		LocalDate FechaCreacioncuentaPrivada = cuentaPrivada.getFechaCreacion();
		
		
		double limiteDescubiertoCuentaPrivada = cuentaPrivada.getLimiteDescubierto();
		
		
		boolean embargadaOnoCuentaPrivada = cuentaPrivada.isEmbargada();
		
		
		boolean descubiertaOnoCuentaPrivada = cuentaPrivada.isDescubierta();
		
		
		long diasCuentaAbiertaCuentaPrivada = cuentaPrivada.getDiasCuenta();
		
		System.out.printf("Prueba de los getters de la cuenta privada \n--------------------------------- \nID : %d, \nfecha de creación: %tF, \nlimite descubierto: %.2f, \nestá embargada: %b \nEsta en descubierto:%b \nNumero de dias que lleva la cuenta abierta: %d", id,FechaCreacioncuentaPrivada, limiteDescubiertoCuentaPrivada, embargadaOnoCuentaPrivada,descubiertaOnoCuentaPrivada,diasCuentaAbiertaCuentaPrivada);
		
		
		// 4
		cuentaConjunta = new CuentaBancaria(200.00,FechaCreacioncuentaPrivada);
		try {
		cuentaFamiliar.ingresar(100.00);
		}catch(IllegalArgumentException excepcion6) {
			System.out.println("Error: " + excepcion6.getMessage());
		}catch(IllegalStateException excepcion7) {
			System.out.println("Error: " + excepcion7.getMessage());
		}
		try {
		cuentaConjunta.extraer(100.00);
		}catch(IllegalArgumentException excepcion8) {
			System.out.println("Error: " + excepcion8.getMessage());
		}catch(IllegalStateException excepcion9) {
			System.out.println("Error: " + excepcion9.getMessage());
		}
		try {
		cuentaPrivada.transferir(1100.00,cuentaFamiliar);
		}catch(IllegalArgumentException excepcion10) {
			System.out.println("Error: " + excepcion10.getMessage());
		}catch(IllegalStateException excepcion11) {
			System.out.println("Error: " + excepcion11.getMessage());
		}
		//5
		System.out.println("\n--------------------------------------");
		System.out.println(cuentaConjunta.toString()); 
		System.out.println(cuentaPrivada.toString()); 
		System.out.println(cuentaFamiliar.toString()); 
		
	}

}
