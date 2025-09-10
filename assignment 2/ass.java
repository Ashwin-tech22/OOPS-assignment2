package assignment2;
import java.util.Scanner;

public class newer {
	public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        try {
	            System.out.println("Enter the numerator: ");
	            int numerator = sc.nextInt();
	            System.out.println("Enter the denominator: ");
	            int denominator = sc.nextInt();
	            int result = numerator / denominator;
	            System.out.println("Result: " + result);
	        } 
	        catch (ArithmeticException e) {
	            System.out.println("Error: Division by zero");
	        }

	        sc.close();
	    }
	}

    

