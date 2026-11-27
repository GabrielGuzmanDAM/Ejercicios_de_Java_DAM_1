/*
 * Descripción: Calcular datos concretos del clima de un mes
 * Autor: Gabriel Guzmán
 * Fecha: 26/11/2026
 */

package guzman;

import java.util.Arrays;

public class Gabriel2 {

	public static void main(String[] args) {

		double[] temperaturas = {25.55, 0.68, 25.47, 14.35, 8.15, 8.74, 4.58, 16.12, 30.98, 16.13, 23.28, 16.99, 7.84, 27.53, -3.64, 29.53, 6.04, 11.08, 12.27, 19.28, 27.43, 21.63, 30.19, 26.8, 20.65, 2.88, 9.56, 4.59, 2.24, 4.2, 25.25};
		
		String diaTemperaturaMaxima = pedirDiaMaxorTemperatura(temperaturas);
		
		System.out.println("-------------");
		System.out.println("El dia con la temperatura maxima: " + diaTemperaturaMaxima);
		
		double temperaturaMediaDiasImpares = pedirTemperaturaMediaDiasImpares(temperaturas);
		
		System.out.println("-------------");
		System.out.printf("La temperatura media de los dias impares es: %.2f \n" , temperaturaMediaDiasImpares);
		
	}
	
	//pedirDiaMaxorTemperatura: da el dia con mayor temperatura (String)
	public static String pedirDiaMaxorTemperatura(double[] temperaturas) {
	
		int dia = 1;
		
		int diaMaximo = 0;
		
		double maximo = 0;
		
		maximo = Arrays.stream(temperaturas).max().getAsDouble();
		
		for (int i = 0; i < temperaturas.length; i++) {
			
			if (maximo == temperaturas[i]) {
				
				diaMaximo = dia;
				
			}
			
			dia++;
			
			if (dia > 7) {
				
				dia = 1;
				
			}
			
		}

		
		String diaTemperaturaMaxima = pedirDia(diaMaximo);
		
		return diaTemperaturaMaxima;
	}
	
	//pedirTemperaturaMediaDiasImpares: Da la temperatura media de los dias impares (double)
 static double pedirTemperaturaMediaDiasImpares(double[] temperaturas) {
	
		double suma = 0;
		
		double media;
		
		int contador = 0;
		
		for (int i = 0; i < temperaturas.length; i++) {
			
			if ((i + 1) %2 != 0 ) {
				
				suma += temperaturas[i];
				
				contador ++;
			}
			
			
		}
		
		media = suma/contador;

		
		return media;
	}
	
	//pedirDia: Devuelve el dia del mes corespondiente (String)
		public static String pedirDia(int dia) {
			
			String diaNombre;
		
			switch (dia) {
			    case  1:
			    	diaNombre = "Lunes";
			        break;
			    case 2:
			    	diaNombre = "Martes";
			        break;
			        
			    case 3:
			    	diaNombre = "Miercoles";
			        break;
			        
			    case 4:
			    	diaNombre = "Jueves";
			        break;
			        
			    case 5:
			    	diaNombre = "Viernes";
			        break;
			        
			    case 6:
			    	diaNombre = "Savado";
			        break;
			        
			    default:
			    	diaNombre = "Domingo";
			}
			
			return diaNombre;
		}

}
