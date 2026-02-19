package module1program;

import java.util.Scanner;

public class Assignment17 
{
	 public static void main(String[] args) 
	 {
		 int num1,num2;
		 
		 Scanner scr=new Scanner(System.in);
		 
		 System.out.println("Enter the First number");
		 num1=scr.nextInt();
		 
		 System.out.println("Enter the second number");
		 num2=scr.nextInt();
		 
		 System.out.println("Choose the user choice");
		 System.out.println("1 is the addiation ");
		 System.out.println("2 is the Subtraction ");
		 System.out.println("3 is the Multiplication ");
		 System.out.println("4 is the Division ");
		 
		 System.out.println("ENter the choice only 1-4");
		 int num=scr.nextInt();
		 int result;
		 switch(num)
		 {
		   case 1: 
			      result=num1+num2;
			      System.out.println("your choice is addition so result--->"+result);
			      break;
		   case 2:
			       result=num1-num2;
			       System.out.println("your choice is Subtraction so result--->"+result);
				      break;
		   case 3:
		       result=num1*num2;
		       System.out.println("your choice is Multiplication so result--->"+result);
			      break;
			      
		   case 4:
		       result=num1/num2;
		       System.out.println("your choice is Division so result--->"+result);
			      break;
			      
			default:
				 System.out.println("Invalid choice[applicable only 1-4 choice");
		
	}
		 scr.close();
	 
	
}
}
