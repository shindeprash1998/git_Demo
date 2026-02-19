package module1program;

public class Assignment39 
{
	public static void main(String[] args) 
	{
		 int array1[]=new int[3];
		 array1[0]=100;
		 array1[1]=200;
		 array1[2]=300;
		 
		 int numtobecheck =300;
		 
		 for(int i=0;i<array1.length;i++)
		 {
			 if(numtobecheck==array1[i])
			 {
				 System.out.println("yes 100 is part of array");
				 System.out.println("index of 100 is :"+i);
			 }
			  
		 }
		 
				 
				
				
			}
}