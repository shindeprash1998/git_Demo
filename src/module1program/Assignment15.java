package module1program;
import java.util.Scanner;
//Java Program: Calculate Area & Circumference of a Rectangle Using Scanner
public class Assignment15 
{
	    public static void main(String[] args) 
	    {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter length: ");
	        double length = sc.nextDouble();

	        System.out.print("Enter breadth: ");
	        double breadth = sc.nextDouble();

	    
	        double area = length * breadth;
	        double circumference = 2 * (length + breadth);

	      
	        System.out.println("Area of Rectangle: " + area);
	        System.out.println("Circumference (Perimeter) of Rectangle: " + circumference);

	        sc.close();
	    }
	}



