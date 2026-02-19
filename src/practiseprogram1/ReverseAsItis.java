package practiseprogram1;

import java.util.Scanner;

public class ReverseAsItis 
{
	public static void main(String[] args) 
	{
		System.out.println("ENter a String");
		Scanner scr=new Scanner(System.in);
		String input=scr.nextLine();
		String [] words=input.split(" ");
		
		for(String word :words)
		{
			for(int i=word.length()-1;i>=0;i--)
			{
				System.out.print(word.charAt(i));
			}
			System.out.print(" ");
		}
		scr.close();
		
		
	}

}
