package module1program;

import java.util.Scanner;

public class Assignment6 
{
	public static void main(String[] args) 
	{
		int marks;
		System.out.println("ENter the marks for the student will provide result");
		Scanner scr=new Scanner(System.in);
		marks=scr.nextInt();
		
		if(marks >=90)
		{
			System.out.println("Student will be First Grade");
		}
		else if(marks>=80)
		{
			System.out.println("Student will be second grade");
		}
		else if(marks>=50)
		{
			System.out.println("Student will be third grade");
		}
		
		else
		{
			System.out.println("Student will be failed");
		}
		scr.close();

}
}
