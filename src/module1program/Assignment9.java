package module1program;

import java.util.Scanner;
//WAP to check person can vote only if he/she is 18 or above and should not vote if age is less.

public class Assignment9 
{
		
		public static void main(String[] args) 
		{
			int age;
			System.out.println("ENter the age of person");
			Scanner scr=new Scanner(System.in);
			age=scr.nextInt();
			
			if(age>18)
			{
				System.out.println("Person is eligible for the voting system");
			}
			else
			{
				System.out.println("Person is not eligible for the voting system");
			}
			scr.close();
	    }

}
