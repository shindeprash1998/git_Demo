package practiseprogram1;

import java.util.Arrays;

public class ArrayEquals 
{
	public static void main(String[] args) 
	{
		
		int array1[]=new int[3];
		
		array1[0]=10;
		array1[1]=100;
		array1[2]=1000;
		
		int array2[]=new int[array1.length];
		array2[0]=10;
		array2[1]=100;
		array2[2]=1000;
		
		boolean b1=Arrays.equals(array1, array2);
		if(b1==true)
		{
			System.out.println("yes array are equals");
		}
		else
		{
			System.out.println("not same arrays");
		}
		
		
	}

}
