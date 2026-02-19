package module1program;

import java.util.Arrays;

public class Assignment37 
{
	public static void main(String[] args) 
	{
		int array1[]=new int[4];
		array1[0]=100;
		array1[1]=120;
		array1[2]=500;
		array1[3]=540;
		
		int array2[]=new int[array1.length];
		array2[0]=100;
		array2[1]=120;
		array2[2]=500;
		array2[3]=540;
		
		boolean b1=Arrays.equals(array1, array2);
		
		if(b1==true)
		{
			System.out.println("arrays are same");
		}
		else
		{
			System.out.println("arrays are not same");
		}
				
		
	 
		 
}
}