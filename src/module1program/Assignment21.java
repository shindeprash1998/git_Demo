package module1program;

import java.util.Scanner;

public class Assignment21 {

	public static void main(String[] args)
	{
		Scanner scr=new Scanner(System.in);
		
		for(int i=1;i<=10;i++)
		{
			System.out.println("Student:"+i+":");
			
			System.out.println("ENter the first number");
			int num1=scr.nextInt();
			
			System.out.println("ENter the second number");
			int num2=scr.nextInt();
			
			int sum=num1+num2;
			
			 System.out.println("Addition = " + sum);
			
			
		}

		
		scr.close();
	}
	

}
