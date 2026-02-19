package module1program;



public class Assignment100 
{
		
		public static void main(String[] args) 
		{
			 try
			 {
				 int a=10;
				 int b=0;
				 
				 //Excpetion 1 
				 
				 //int result=a/b;
				 //System.out.println(result);
				 
				 //Exception 2
				 
				 int result1[]= {12,34,1};
				 System.out.println(result1[5]);
				 
			 }
			 catch(ArithmeticException e)
			 {
				 System.out.println("Arithmatic exception occred"+e);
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
