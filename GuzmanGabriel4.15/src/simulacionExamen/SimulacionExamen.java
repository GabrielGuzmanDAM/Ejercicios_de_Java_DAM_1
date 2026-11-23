/*
 * Descripción: Usar metodos para calcular media de estudiantes, notas y mas.
 * Autor: Gabriel Guzmán
 * Fecha: 23/11/2026
 */


package simulacionExamen;

import java.util.Scanner;

public class SimulacionExamen {

	public static void main(String[] args) {
		
		final int NUM_ALUMNO = 8;
		final int NUM_MATERIAS = 4;
		
		int notas[][] = new int [NUM_ALUMNO][NUM_MATERIAS];
		
		String[] alumnos = {"José","Miguel","Juan","Pedro","María",
				"Irene","Carmen","Gracia"};
		
		String[] materias = {"lengua","inglés","física","música"};
		
		int random;
		
		for (int i = 0; i < materias.length; i++) {
			
			System.out.print( materias[i] + " | ");
		}
		
		System.out.print("\n-----------------------------------\n");
		
		for (int i = 0; i < NUM_ALUMNO; i++) {
			
			System.out.print("Alumno " + alumnos[i] + ": ");
			
			for (int j = 0; j < NUM_MATERIAS; j++) {
				
				random =(int) (Math.random()*10);
				
				notas[i][j] = random;
				
				System.out.print(notas[i][j] + " | ");
				
			}
			System.out.print("\n-----------------------\n");
		}
		
		System.out.println("--------------");
		System.out.println("Media de cada alumno");
		System.out.println("--------------");
		
		double [] mediasAlumnos = new double [NUM_ALUMNO];
		
		mediasAlumnos = pedirMediaAlumnos(notas);
		
		for (int i = 0; i < NUM_ALUMNO; i++) {
			
			System.out.printf("Alumno %s media: %.2f \n", alumnos[i], mediasAlumnos[i]);
			

		}
		
		System.out.println("--------------");
		System.out.println("Media de cada metaria");
		System.out.println("--------------");
		
		double [] mediasMaterias = new double [NUM_MATERIAS];
		
		mediasMaterias = pedirMediaMaterias(notas);
		
		for (int i = 0; i < NUM_MATERIAS; i++) {
			
			System.out.printf("materia %s media: %.2f \n", materias[i], mediasMaterias[i]);
			
		}
		
		
		System.out.println("--------------");
		System.out.println("Alumno con nota mas baja");
		System.out.println("--------------");
		
		String alumno = pedirAlumnoNotaMasBaja(notas ,alumnos);
		
		System.out.printf("El alumno con la nota mas baja: %s \n", alumno);
		
		System.out.println("--------------");
		System.out.println("La primera materia con suspenso");
		System.out.println("--------------");
		
		String materia = pedirPrimeraMateriaConSuspenso(notas ,materias);
		
		System.out.printf("Materia: %s \n", materia);
		
	}
	
	//pedirMediaAlumno: da la media de todos los alumnos (double[])
	public static double[] pedirMediaAlumnos(int[][] notas) {
	
		final int NUM_ALUMNO = 8;
		final int NUM_MATERIAS = 4;
		
		int suma = 0;
		
		double[] media = new double [NUM_ALUMNO];
			
		for (int i = 0; i < NUM_ALUMNO; i++) {
			
			suma = 0;
			
			for (int j = 0; j < NUM_MATERIAS; j++) {
				
				suma += notas[i][j];
				
			}
			
			media[i] = (double) suma / NUM_MATERIAS;
			
		}		
		
		return media;
	}
	
	//pedirMediaAlumno: da la media de todos los alumnos (double[])
	public static double[] pedirMediaMaterias(int[][] notas) {
	
		final int NUM_ALUMNO = 8;
		final int NUM_MATERIAS = 4;
		
		int suma = 0;
		
		double[] media = new double [NUM_MATERIAS];
			
		for (int i = 0; i < NUM_MATERIAS; i++) {
			
			suma = 0;
			
			for (int j = 0; j < NUM_ALUMNO; j++) {
				
				suma += notas[j][i];
				
			}
			
			media[i] = (double) suma / NUM_MATERIAS;
			
		}	
		
		return media;
	}
	
	//pedirAlumnoNotaMasBaja: el estudiante con la nota mas baja (String)
	public static String pedirAlumnoNotaMasBaja(int[][] notas , String[] alumnos) {
	
		final int NUM_ALUMNO = 8;
		final int NUM_MATERIAS = 4;
		
		int notaMasBaja = 10;
		
		String Alumno = "";
		
		double[] media = new double [NUM_MATERIAS];
			
		for (int i = 0; i < NUM_MATERIAS; i++) {
			
			for (int j = 0; j < NUM_ALUMNO; j++) {
				
				if(notas[j][i] < notaMasBaja){
					
					notaMasBaja = notas[j][i];
					
					Alumno = alumnos[j];
					
				}
				
			}
				
		}	
		
		return Alumno;
	}
	
	//pedirPrimeraMateriaConSuspenso: la primera materia en suspenso (String)
	public static String pedirPrimeraMateriaConSuspenso(int[][] notas , String[] materias) {
	
		final int NUM_ALUMNO = 8;
		final int NUM_MATERIAS = 4;
		
		String materia = "";
		
		boolean primero = true;
		
		double[] media = new double [NUM_MATERIAS];
		
		for (int i = 0; i < NUM_MATERIAS; i++) {
			
			for (int j = 0; j < NUM_ALUMNO; j++) {
				
				if(notas[j][i] < 4 && primero){
					
					materia = materias[i];
					
					primero = false;
					
				}
				
			}
				
		}	
			
		
		return materia;
	}

}
