/*
 * Descripción: Clase principal que prueba la clase CuentaBancaria, creando diferentes tipos de cuentas y realizando operaciones sobre ellas, manejando excepciones según sea necesario.
 * Autor: Gabriel Guzmán
 * Fecha: 04/12/2026
 */
package ejercicio01;

import java.time.LocalDate;
import java.util.Scanner;

import libtarea3.CuentaBancaria;

public class Ejercicio1 {
	Scanner pedido = new Scanner(System.in);

	public static void main(String[] args) {
		Scanner pedido = new Scanner(System.in);
		
		// 1.
		CuentaBancaria cuentaBancaria_Privada = null;
		CuentaBancaria cuentaBancaria_Conjunta = null;
		CuentaBancaria cuentaBancaria_Familiar = null;
		
		//2. Provamos exepciones
		
		//2.1. fecha no valida
		try {
			
			cuentaBancaria_Privada = new CuentaBancaria(1000,LocalDate.of(2040, 1, 1), 2000);

		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		//2.2. saldo negativo
			
		try {
			
			cuentaBancaria_Privada = new CuentaBancaria(-1000,LocalDate.now(), 2000);
			
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}	
		
		//2.3. cuenta valida cuentaBancaria_Privada
		
		try {
			
			cuentaBancaria_Privada = new CuentaBancaria(1000,LocalDate.of(2021, 7, 1), -2000);
			
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}	
		
		System.out.println("-------------");
		System.out.println("Cuenta privaba: " + cuentaBancaria_Privada.toString());
		
		//2.4. cuenta valida cuentaBancaria_Privada
		
		try {
			
			cuentaBancaria_Conjunta = new CuentaBancaria(2000,LocalDate.of(2021, 7, 1));
			
		} catch (IllegalArgumentException e) {
			System.out.println("Error: " + e.getMessage());
		}	
		
		System.out.println("-------------");
		System.out.println("Cuenta Conjunta: " + cuentaBancaria_Conjunta.toString());
		
		//2.5. cuenta valida cuentaBancaria_Familiar
		
		cuentaBancaria_Familiar = new CuentaBancaria();
		
		System.out.println("-------------");
		System.out.println("Cuenta Familiar: " + cuentaBancaria_Familiar.toString());
		
		//3. Usar los metodos getter de la clase CuentaBancaria
		
		System.out.println("-------------");
		
		//3.1.identificador de la cuentaBancaria_Privada
		
		System.out.println("Identificador de la cuenta privada: " + cuentaBancaria_Privada.	getId());
		
		//3.2.fecha de creación de la cuentaBancaria_Privada
		
		System.out.println("Fecha de creación de la cuenta privada: " + cuentaBancaria_Privada.getFechaCreacion());
		
		//3.3.Limite de descubierto de la cuentaBancaria_Privada
		
		System.out.println("Limite de descubierto de la cuenta privada: " + cuentaBancaria_Privada.getLimiteDescubierto());
		
		//3.4.embargado de la cuentaBancaria_Privada
		
		System.out.println("Embargado de la cuenta privada: " + cuentaBancaria_Privada.isEmbargada());
		
		//3.5.Descubierto de la cuentaBancaria_Privada
		
		System.out.println("Descubierto de la cuenta privada: " + cuentaBancaria_Privada.isDescubierta());
		
		//3.6.Numero de dias de la cuentaBancaria_Privada
		
		System.out.println("Numero de dias de la cuenta privada: " + cuentaBancaria_Privada.getDiasCuenta());
		
		// operasiones de las cuentas bancarias
		
		//4.1. ingresar en cienta familiar		
		try {
			cuentaBancaria_Familiar.ingresar(100);
		} catch (IllegalArgumentException  e) {
			System.out.println("Error: " + e.getMessage());
		} catch (IllegalStateException  e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		//4.2. Extraer de cuenta conjunta		
		try {
			cuentaBancaria_Conjunta.extraer(100);
		} catch (IllegalArgumentException  e) {
			System.out.println("Error: " + e.getMessage());
		} catch (IllegalStateException  e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		//4.3. Transferir de cuenta privada a familiar
		
		try {
			cuentaBancaria_Privada.transferir(1100,cuentaBancaria_Familiar);
		} catch (IllegalArgumentException  e) {
			System.out.println("Error: " + e.getMessage());
		} catch (IllegalStateException  e) {
			System.out.println("Error: " + e.getMessage());
		}
		
		//5. Mostrar las cuentas bancarias
		
		//5.1. Mostrar la cuentaBancaria_Privada
		System.out.println("-------------");
		System.out.println("Cuenta privaba: " + cuentaBancaria_Privada.toString());
		
		//5.2. Mostrar la cuentaBancaria_Conjunta
		System.out.println("-------------");
		System.out.println("Cuenta Conjunta: " + cuentaBancaria_Conjunta.toString());
		
		//5.3. Mostrar la cuentaBancaria_Familiar
		System.out.println("-------------");
		System.out.println("Cuenta Familiar: " + cuentaBancaria_Familiar.toString());
		
		
		
	}	
	
}

