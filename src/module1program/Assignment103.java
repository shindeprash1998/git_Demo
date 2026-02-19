package module1program;
public class Assignment103 
{
		public static void main(String[] args) 
		{
			 try
			 {
				 int a=10;
				 int b=0;
				 
				try
				{
					int result=a/b;
					System.out.println(result);
				}
				catch(ArithmeticException e)
				{
					System.out.println("Arithmetic Exception occured divide by 0");
				}
				 
				 int result1[]= {12,34,1};
				 System.out.println(result1[5]);
				 
			 }
		
			 catch(ArrayIndexOutOfBoundsException e)
			 {
				 System.out.println("Array Index exception" +e);
			 }
			 catch(Exception e)
			 {
				 System.out.println("General excpetion occured");
			 }
	    }

}
