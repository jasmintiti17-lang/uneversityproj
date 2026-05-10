package Exercice3;
import java.util.*;
public class main {
   public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter manager name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter salary: ");
	        double salary = sc.nextDouble();

	        System.out.print("Enter bonus: ");
	        double bonus = sc.nextDouble();
	        Manager m = new Manager(name, salary, bonus);
	        System.out.println("\nManager Information:");
	        System.out.println(m);

	        sc.close();
	    }
	}
	
