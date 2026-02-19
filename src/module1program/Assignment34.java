package module1program;
//WAP to enter the value of Array at run time

import java.util.Scanner;

public class Assignment34 
{
	public static void main(String[] args) 
	{
		Scanner scr=new Scanner(System.in); 
		
		System.out.println("Enter the size of array:");
		int size=scr.nextInt();
		
		//Declare array
		int[] arr=new int[size];
		
		System.out.println("ENter size "+size);
		
		for(int i=0;i<size;i++)
		{
			arr[i]=scr.nextInt();
		}
		
		for(int i=0;i<size;i++)
		{
			System.out.println("aaray:"+arr[i]);
		}
		
		scr.close();

	}
	
}
