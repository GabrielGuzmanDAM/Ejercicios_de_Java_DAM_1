/*
 * Descripción:
 * Autor: Gabriel Guzmán
 * Fecha: 30/11/2026
 */

package fechas;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Scanner;
import java.time.Period;

public class TiempoTrascurido {

	public static void main(String[] args) {
		Scanner pedido = new Scanner(System.in);

		//--------------------------------------
		LocalDate fecha;
		
		LocalDate fechaHoy = LocalDate.now();
				
		System.out.println("-------------");
		System.out.print("Dame una fecha (aaaa-mm-dd): ");;
		String fechaTexto = pedido.nextLine();
		
		fecha = LocalDate.parse(fechaTexto);
		
		//----------------------------------------
		
		Period periodo = Period.between(fechaHoy, fecha);
		
		String formato = String.format("%d años, %d meses y %d días",periodo.getYears(),periodo.getMonths(),periodo.getDays());
		 
		System.out.println("-------------");
		System.out.println(formato);
		
		//-------------------------------------
		LocalTime hora;
		
		LocalTime horaHoy = LocalTime.now();
		
		System.out.println("-------------");
		System.out.print("Dame una hora (HH:SS): ");;
		String horaTexto = pedido.nextLine();
		
		hora = LocalTime.parse(horaTexto);
		
		Duration duracion;
		
		Duration periodoHora = Duration.between(horaHoy, hora);
		
		String formatoHora = String.format("%d Horas, %d minutos y %d segundos",periodoHora.toHoursPart(),periodoHora.toMinutesPart(),periodoHora.toMinutesPart());
		 
		System.out.println("-------------");
		System.out.println(formatoHora);
		
		//-------------------------------------
		
		LocalDateTime fechaHora = LocalDateTime.of(fecha, hora);
		
		System.out.println("-------------");
		System.out.println(fechaHora);
		
		
		
	}

}
