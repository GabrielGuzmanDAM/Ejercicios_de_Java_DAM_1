package metodosLista;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class LlamadasVariables {
	
	//------------------------------------------------------------------------------
	//INDICE
	//------------------------------------------------------------------------------
	// pedirInt: Pide un numero entero al usuario y lo devuelve, trata las excepciones (int)
	// pedirDouble: Pide un numero al usuario y lo devuelve, trata las excepciones (double)
	// pedirString: Pide un texto al usuario y lo devuelve, trata las excepciones (Strin)
	// pedirBoolean: Pide un boolean al usuario y lo devuelve, trata las excepciones (boolean)
	// pedirChar: Pide un char al usuario y lo devuelve, trata las excepciones (char)
	//------------------------------------------------------------------------------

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
	
	// pedirString: Pide un texto al usuario y lo devuelve, trata las excepciones (Strin)
	public static String pedirString(Scanner pedido) {

	    String texto = "";
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            texto = pedido.nextLine();

	        } catch (InputMismatchException e1) {

	            System.out.println("Error: Debes introducir un texto." + e1.getMessage());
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

	    return texto;
	}
	
	// pedirBoolean: Pide un boolean al usuario y lo devuelve, trata las excepciones (boolean)
	public static boolean pedirBoolean(Scanner pedido) {

	    boolean valor = false;
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            valor = pedido.nextBoolean();

	        } catch (InputMismatchException e1) {

	            System.out.println("Error: Debes introducir un valor booleano (true/false)." + e1.getMessage());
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

	    return valor;
	}
	
	// pedirChar: Pide un char al usuario y lo devuelve, trata las excepciones (char)
	public static char pedirChar(Scanner pedido) {

	    char caracter = '\0';
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            String input = pedido.nextLine();
	            if (input.length() != 1) {
	                throw new InputMismatchException("Debes introducir un solo caracter.");
	            }
	            caracter = input.charAt(0);

	        } catch (InputMismatchException e1) {

	            System.out.println("Error: Debes introducir un solo caracter." + e1.getMessage());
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

	    return caracter;
	}
	
	//pedirArrayInt: pide un array de int al usuario. (int[])
	public static int[] pedirArrayInt(Scanner pedido, int longitud) {
		
		int[] numeros = new int[longitud];
		
		for (int i = 0; i < numeros.length; i++) {
			
			System.out.println("-------------");
			System.out.print("Dame un numero: ");
			numeros[i] = pedirInt(pedido);
			
		}
		
		return numeros;
	}


}
