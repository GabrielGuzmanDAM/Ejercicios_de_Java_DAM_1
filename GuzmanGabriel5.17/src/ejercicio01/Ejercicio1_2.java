/*
 * Descripción: Clase principal que prueba la clase CuentaBancaria, creando diferentes tipos de cuentas y realizando operaciones sobre ellas, manejando excepciones según sea necesario.
 * Autor: Gabriel Guzmán
 * Fecha: 04/12/2026
 */
package ejercicio01;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

import libtarea3.CuentaBancaria;

public class Ejercicio1_2 {
	Scanner pedido = new Scanner(System.in);

	public static void main(String[] args) {
		Scanner pedido = new Scanner(System.in);
		
		int opcion = 0;
		
		boolean salir = false;
	
		//Creamos una interfas donde puedes crear, visualizar y operar con las cuentas bancarias
		
		do {
			
			System.out.println("-----------------------------------------------------");
			System.out.println("Bienvenido al programa de gestion de cuentas bancarias");
			System.out.println("-----------------------------------------------------");
			System.out.println("1. Crear cuenta bancaria");
			System.out.println("2. Visualizar cuenta bancaria");
			System.out.println("3. Operar con cuenta bancaria");
			System.out.println("4. Salir");
			System.out.println("-----------------------------------------------------");
			
			do {
				System.out.print("Elige una opcion: ");
				opcion = pedirInt(pedido);
				
				if (opcion < 1 || opcion > 4) {
					System.out.println("Error: Debes introducir un numero entre 1 y 4");
				}
				
			} while (opcion < 1 || opcion > 4);
			
			
			switch (opcion) {
			
				case 1:
					//Crear cuenta bancaria
					System.out.println("-----------------------------------------------------");

					System.out.println("Has elegido crear una cuenta bancaria");
					//Aqui iria el codigo para crear una cuenta bancaria
					break;
					
				case 2:
					//Visualizar cuenta bancaria
					System.out.println("-----------------------------------------------------");
					System.out.println("Has elegido visualizar una cuenta bancaria");
					System.out.println("-----------------------------------------------------");
					//Aqui iria el codigo para visualizar una cuenta bancaria
					
					//pedimos el id de la cuenta bancaria al usuario
					do {
						System.out.print("Dame el id de la cuenta bancaria: ");
						opcion = pedirInt(pedido);
						
						if (opcion < 1) {
							System.out.println("Error: Debes introducir un numero mayor que 0");
						} else if
						
					} while (opcion < 1);
					
					break;
				
				case 3:
					//Operar con cuenta bancaria
					System.out.println("-----------------------------------------------------");

					System.out.println("Has elegido operar con una cuenta bancaria");
					//Aqui iria el codigo para operar con una cuenta bancaria
					break;
					
				case 4:
					//Salir
					System.out.println("-----------------------------------------------------");

					System.out.println("Saliendo del programa...");
					salir = true;
					break;
			}
		
		} while (salir);
		


		
	}
		
	
	//pedirSaldo: pide un double al usuario (double)
	public static double pedirSaldo(double saldo) {
		Scanner pedido = new Scanner(System.in);
		
		boolean error = false;
		
		do {
			
			saldo = pedirDouble(pedido);
			
			if (saldo < 0) {
				System.out.println("Error: Debe de introducir un saldo positivo");
				error = true;
			} else {
				error = false;
			}
			
		}while (error);
		
		return saldo;
	}
	
	//pedirLimiteDescubierto: pide un double al usuario (double)
	public static double pedirLimiteDescubierto(double limiteDescubierto) {
		Scanner pedido = new Scanner(System.in);
		
		boolean error = false;
		
		do {
			
			limiteDescubierto = pedirDouble(pedido);
			
			if (limiteDescubierto < 0) {
				System.out.println("Error: Debe de introducir un limite descubierto positivo");
				error = true;
			} else {
				error = false;
			}
			
		}while (error);
		
		return limiteDescubierto;
	}
	
	//pedirFechaCreacion: pide un LocalDare al usuario (LocalDate)
	public static LocalDate pedirFechaCreacion(LocalDate fechaCreacion) {
		Scanner pedido = new Scanner(System.in);
		
		boolean error = false;
		
		do {
			
			fechaCreacion = pedirLocalDate(pedido);
			
			if (fechaCreacion.isAfter(LocalDate.now())) {
				System.out.println("Error: Debe de introducir una fecha anterior a la actual");
				error = true;
			} else {
				error = false;
			}
			
		}while (error);
		
		return fechaCreacion;
	}
	
	//------------------------------------------------------------------------
	
	// pedirInt: Pide un numero entero al usuario y lo devuelve, trata las excepciones (int)
	public static int pedirInt(Scanner pedido) {

	    int numero = 0;
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            numero = pedido.nextInt();

	        } catch (InputMismatchException e1) {

	            System.out.println("Error: Debes introducir un numero entero." + e1.getMessage());
	            pedido.nextLine();
	            error = true;

	        } catch (NoSuchElementException e2) {

	            System.out.println("Error: No hay mas datos para leer." + e2.getMessage());
	            error = true;

	        } catch (IllegalStateException e3) {

	            System.out.println("Error: El Scanner esta cerrado." + e3.getMessage());
	            error = true;

	        }

	    } while (error);

	    return numero;
	}
	
	// pedirDouble: Pide un numero al usuario y lo devuelve, trata las excepciones (double)
	public static double pedirDouble(Scanner pedido) {

	    double numero = 0;
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            numero = pedido.nextDouble();

	        } catch (InputMismatchException e1) {

	            System.out.println("Error: Debes introducir un numero." + e1.getMessage());
	            pedido.nextLine();
	            error = true;

	        } catch (NoSuchElementException e2) {

	            System.out.println("Error: No hay mas datos para leer." + e2.getMessage());
	            error = true;

	        } catch (IllegalStateException e3) {

	            System.out.println("Error: El Scanner esta cerrado." + e3.getMessage());
	            error = true;

	        }

	    } while (error);

	    return numero;
	}
	
	// pedirLocalDate: Pide un LocalDate al usuario y lo devuelve, trata las excepciones (LocalDate)
	public static LocalDate pedirLocalDate(Scanner pedido) {

	    LocalDate fecha = null;
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            String fechaString = pedido.nextLine();
	            fecha = LocalDate.parse(fechaString);

	        } catch (DateTimeParseException e1) {

	            System.out.println("Error: Debes introducir una fecha en formato yyyy-MM-dd." + e1.getMessage());
	            error = true;

	        } catch (NoSuchElementException e2) {

	            System.out.println("Error: No hay mas datos para leer." + e2.getMessage());
	            error = true;

	        } catch (IllegalStateException e3) {

	            System.out.println("Error: El Scanner esta cerrado." + e3.getMessage());
	            error = true;

	        }

	    } while (error);

	    return fecha;
	}
	
}