/*
 * Descripción: Calcular el coste de un lote de productos
 * Autor: Gabriel Guzmán
 * Fecha: 26/11/2026
 */

package guzman;

import java.util.Scanner;

public class Gabriel1 {

	public static void main(String[] args) {
		Scanner pedido = new Scanner(System.in);
		
		final double PRECIO = 20.33;
		final double PRECIO_DESCUENTO_1 = 18.66;
		final double PRECIO_DESCUENTO_2 = 16;
		final double NUMERO_MAXIMO_PRODUCTOS = 7;
		
		final int DESCUENTO_1 = 11;
		final int DESCUENTO_2 = 13;
		
		int numeroProductos = 0;
		double precioTotal = 0;
		double precioProducto = 0;
		int contador = 0;
		
		String nombre;
		int cantidad;
		
		boolean fin = false;
		
		boolean error = false;
		
		do {
						
			System.out.println("-------------");
			System.out.print("Nombre del producto: ");
			nombre = pedido.nextLine();
			
			
			do {
				
				error = false;
				
				System.out.println("-------------");
				System.out.print("Unidades del producto: ");
				cantidad = pedido.nextInt();
				
				if (cantidad < 1 || cantidad > 15) {
					
					error = true;
					
					System.out.println("-------------");
					System.out.println("ERROR: Las unidades tienen que estar entre 1 y 15");
					
				}
				
				
			} while (error);
			
			numeroProductos += cantidad;
			contador ++;
			
			for (int i = 1; i <= cantidad; i++) {
				
				if (i < DESCUENTO_1) {
					
					precioProducto += PRECIO;
					
				} else if (i < DESCUENTO_2) {
					
					precioProducto += PRECIO_DESCUENTO_1;
					
				} else {
					
					precioProducto += PRECIO_DESCUENTO_2;

				}
				
			}
			
			precioTotal += precioProducto;
			
			
			System.out.println("-------------");
			System.out.printf("El importe de %s es de %.2f corespondiente a %d unidades \n", nombre, precioProducto, cantidad );
			
			precioProducto = 0;
			
			 pedido.nextLine();
			 
			 if (NUMERO_MAXIMO_PRODUCTOS == contador) {
				 
				 fin = true;
				
			}
			
		} while (!fin);
		
		System.out.println("-------------");
		System.out.printf("Se han procesado %d unidades de productos con importe de %.2f$", numeroProductos, precioTotal );
		
		
	}

}
