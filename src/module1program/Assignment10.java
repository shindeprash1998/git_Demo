package module1program;

import java.util.Scanner;

public class Assignment10 
{
	
		//@SuppressWarnings("resource")
		public static void main(String[] args) 
		{
			
			Scanner scr=new Scanner(System.in);
			System.out.println("ENter the choice\n ");
			int ch=scr.nextInt();
			switch(ch)
			{
			case 1: System.out.println("opening in chrome browser");
			break;
			case 2:System.out.println("Openin in the opera");
			break;
			case 3:System.out.println("Opening in firebox browser");
			break;
			
			
			default: System.out.println("wrong input");
			
			scr.close();
			}
		}

}
