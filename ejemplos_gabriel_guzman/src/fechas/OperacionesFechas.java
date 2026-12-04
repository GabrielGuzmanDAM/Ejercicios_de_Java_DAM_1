/*
 * Descripción
 * Autor: Gabriel Guzmán
 * Fecha: 26/11/2026
 */

package fechas;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

public class OperacionesFechas {

	public static void main(String[] args) {
		Scanner pedido = new Scanner(System.in);

		//--------------------------------------
		LocalDate fecha1;
		
		System.out.println("-------------");
		System.out.println("Dame un año: ");;
		int ano = pedido.nextInt();
		
		System.out.println("-------------");
		System.out.println("Dame un mes: ");;
		int mes = pedido.nextInt();
		
		System.out.println("-------------");
		System.out.println("Dame un día: ");;
		int dia = pedido.nextInt();
		
		fecha1 = LocalDate.of(ano, mes, dia);
		
		System.out.println("-------------");
		System.out.println("La fecha es: " + fecha1.toString());
		
		//-------------------------------------
		LocalDate fecha2;
		
		pedido.nextLine();
		
		System.out.println("-------------");
		System.out.println("Dame una fecha (aaaa-mm-dd): ");;
		String fecha = pedido.nextLine();
		
		fecha2 = LocalDate.parse(fecha);
		
		DayOfWeek diaSemana = fecha2.getDayOfWeek();
		
		System.out.println("-------------");
		System.out.println("La fecha es: " + diaSemana.toString());
		//----------------------------------------
		
		LocalDate fecha3 = fecha2.plusMonths(3);
		
		System.out.println("-------------");
		System.out.println("La fecha es: " + fecha3.toString());
		
		//--------------------------------------------
		
		LocalDate fecha4 = LocalDate.now();
		
		System.out.println("-------------");
		System.out.println("La fecha es: " + fecha4.toString());
	}

}
