package module1program;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Assignment102 
{
		public static void main(String[] args) 
		{
			Scanner scr=new Scanner(System.in);
			 try
			 {
				  //input missmatch exception
				 System.out.println("ENter size of array:");
				 int size=scr.nextInt();
				 
				 //negevitve exception
				 int arr[]=new int[size];
				 
				 //arithmatic exception
				 System.out.println("ENter number to divide by 100");
				 int num=scr.nextInt();
				 int result=100/num;
				
			 }
			 catch (InputMismatchException e) {
		            System.out.println("InputMismatchException: Please enter only integer values.");
		        }
		        catch (NegativeArraySizeException e) {
		            System.out.println("NegativeArraySizeException: Array size cannot be negative.");
		        }
		        catch (ArithmeticException e) {
		            System.out.println("ArithmeticException: Division by zero is not allowed.");
			 scr.close();
	    }

}
}
