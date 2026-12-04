package metodosLista;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class LlamadasObjetos {
	
	//------------------------------------------------------------------------------
	//INDICE
	//------------------------------------------------------------------------------
	// pedirLocalDate: Pide un LocalDate al usuario y lo devuelve, trata las excepciones (LocalDate)
	// pedirLocalTime: Pide un LocalTime al usuario y lo devuelve, trata las excepciones (LocalTime)
	// pedirLocalDateTime: Pide un LocalDateTime al usuario y lo devuelve, trata las excepciones (LocalDateTime)
	//------------------------------------------------------------------------------

	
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
	
	// pedirLocalTime: Pide un LocalTime al usuario y lo devuelve, trata las excepciones (LocalTime)
	public static LocalTime pedirLocalTime(Scanner pedido) {

	    LocalTime hora = null;
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            String horaString = pedido.nextLine();
	            hora = java.time.LocalTime.parse(horaString);

	        } catch (DateTimeParseException e1) {

	            System.out.println("Error: Debes introducir una hora en formato HH:mm:ss." + e1.getMessage());
	            error = true;

	        } catch (NoSuchElementException e2) {

	            System.out.println("Error: No hay mas datos para leer." + e2.getMessage());
	            error = true;

	        } catch (IllegalStateException e3) {

	            System.out.println("Error: El Scanner esta cerrado." + e3.getMessage());
	            error = true;

	        }

	    } while (error);

	    return hora;
	}
	
	// pedirLocalDateTime: Pide un LocalDateTime al usuario y lo devuelve, trata las excepciones (LocalDateTime)
	public static LocalDateTime pedirLocalDateTime(Scanner pedido) {

	    LocalDateTime fechaHora = null;
	    boolean error = false;

	    do {
	        error = false;

	        try {

	            String fechaHoraString = pedido.nextLine();
	            fechaHora = java.time.LocalDateTime.parse(fechaHoraString);

	        } catch (DateTimeParseException e1) {

	            System.out.println("Error: Debes introducir una fecha y hora en formato yyyy-MM-ddTHH:mm:ss." + e1.getMessage());
	            error = true;

	        } catch (NoSuchElementException e2) {

	            System.out.println("Error: No hay mas datos para leer." + e2.getMessage());
	            error = true;

	        } catch (IllegalStateException e3) {

	            System.out.println("Error: El Scanner esta cerrado." + e3.getMessage());
	            error = true;

	        }

	    } while (error);

	    return fechaHora;
	}
	
	//------------------------------------------------------------------------------


}
