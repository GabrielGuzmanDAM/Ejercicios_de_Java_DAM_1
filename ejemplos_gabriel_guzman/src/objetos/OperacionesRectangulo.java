package objetos;

import java.awt.Point;
import java.awt.Rectangle;
import java.util.Scanner;

public class OperacionesRectangulo {

	public static void main(String[] args) {
		Rectangle rectangle1;
		Rectangle rectangle2;

		rectangle1 = new Rectangle(5, 10, 20, 30);
		
		Point punto1 = new Point(5, 10);
		
		rectangle2 = new Rectangle(punto1);
		
		
		System.out.println("-------------");
		System.out.println(rectangle1.toString());
		System.out.println(rectangle2.toString());
		
		
		Rectangle rectangle3;
		rectangle3 = new Rectangle(5, 10, 20, 30);
		
		double area = Area(rectangle3);
		double volumen = volumen(rectangle3);
		
		System.out.println("-------------");
		System.out.println(rectangle3.toString());
		System.out.printf("El area es: %.2f%n", area);
		System.out.printf("El volumen es: %.2f%n", volumen);
	}
	
	//Area: Calcula el area de el triangulo (double)
	public static double Area(Rectangle rectangle) {
		
		double area = rectangle.getWidth() * rectangle.getHeight();
		
		return area;
	}
	
	//volumen: Calcula el volumen de el triangulo (double)
	public static double volumen(Rectangle rectangle) {
		
		double volumen = rectangle.getWidth() * rectangle.getHeight() * rectangle.getWidth();
		
		return volumen;
	}

}
