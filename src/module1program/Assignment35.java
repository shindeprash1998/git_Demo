package module1program;

import java.util.Arrays;

public class Assignment35 
{
	public static void main(String[] args) 
	{
		int array1[]=new int[4];
		array1[0]=10;
		array1[1]=20;
		array1[2]=30;
		array1[3]=40;
		
		int array2[]=new int[array1.length];
		
		for(int i=0;i<array1.length;i++)
		{
			array2[i]=array1[i];
		}
		System.out.println("Input arrays:");
		System.out.println(Arrays.toString(array1));
		System.out.println("Output arrays:");
		System.out.println(Arrays.toString(array2));
	}

}
