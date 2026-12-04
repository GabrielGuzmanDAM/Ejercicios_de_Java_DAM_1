package exepciones;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class tratarExepciones {

	public static void main(String[] args) {
		Scanner pedido = new Scanner(System.in);	

		try {
			
			int resultado, denominador;
			
			System.out.println("-------------");
			System.out.print("Introduce un denominador: ");
			denominador = pedido.nextInt();
			
			resultado = 5/denominador;
			
			System.out.println("-------------");
			System.out.println("El resultado es: " + resultado);
			
		} catch (ArithmeticException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (NoSuchElementException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (IllegalStateException e) {
			System.out.println("Error: " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Error: " + e.getMessage());
		}
		//--------------------------------
		
		int numero = pedirEntero();
		
		System.out.println("-------------");
		System.out.println("El numero introducido es: " + numero);
		
	}
	

	// pedirEntero: Pide un numero entero al usuario y lo devuelve,
	// trata las excepciones (int)

	public static int pedirEntero() {

	    Scanner pedido = new Scanner(System.in);

	    int numero = 0;
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            System.out.println("-------------");
	            System.out.print("Introduce un numero entero: ");
	            numero = pedido.nextInt();

	        } catch (InputMismatchException e1) {

	            System.out.println("Error: Debes introducir un numero entero.");
	            pedido.nextLine();
	            error = true;

	        } catch (NoSuchElementException e2) {

	            System.out.println("Error: No hay mas datos para leer.");
	            error = true;

	        } catch (IllegalStateException e3) {

	            System.out.println("Error: El Scanner esta cerrado.");
	            error = true;

	        }

	    } while (error);

	    return numero;
	}

}
