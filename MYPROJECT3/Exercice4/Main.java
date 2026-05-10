package Exercice4;
import java.util.*;
public class Main {
	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter rectangle length: ");
	        double length = sc.nextDouble();

	        System.out.print("Enter rectangle width: ");
	        double width = sc.nextDouble();

	        rectangle rect = new rectangle(length, width);
	        System.out.print("Enter circle radius: ");
	        double radius = sc.nextDouble();
	        circle cir = new circle(radius);
	        System.out.println("\nrectangle:");
	        System.out.println("area = " + rect.area());
	        System.out.println("perimeter = " + rect.perimeter());

	        System.out.println("\ncircle:");
	        System.out.println("area = " + cir.area());
	        System.out.println("perimeter = " + cir.perimeter());

	        sc.close();
	    }
	}