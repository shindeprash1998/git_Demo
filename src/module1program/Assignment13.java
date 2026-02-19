package module1program;

import java.util.Scanner;

//Java Program: Calculate Area & Circumference of a Circle Using Scanner
//Area = π × r²
//Circumference = 2 × π × r

public class Assignment13 
{
    
	public static void main(String[] args) 
	{
		 Scanner scr=new Scanner(System.in);
		 
		    // Input radius
		 System.out.println("Enter the radius");
		 double radius=scr.nextDouble();
		 
		double area=Math.PI*radius*radius;
		double circumstance=2*Math.PI+radius;
		
		System.out.println("Area of circle-->"+area);
		System.out.println("Area if circumstance-->"+circumstance);
		scr.close();
	}

}
