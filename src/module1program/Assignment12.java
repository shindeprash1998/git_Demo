package module1program;

import java.util.Scanner;

public class Assignment12 {

	public static void main(String[] args) 
	{
		 int a,b;
		 System.out.println("Enter the first number");
		 Scanner scr=new Scanner(System.in);
		 a=scr.nextInt();
		 System.out.println("Enter the Second number");
		 b=scr.nextInt();
		 System.out.println("Addition of two number is:"+(a+b));
		 scr.close();

	}

}
