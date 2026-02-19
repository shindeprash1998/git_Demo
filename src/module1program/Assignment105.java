package module1program;



public class Assignment105 
{
		
		public static void main(String[] args) 
		{
			 try
			 {
				 int a=10;
				 int b=0;
				 
				 //Excpetion 1 
				 
				 int result=a/b;
				 System.out.println(result);
				 
		
				 
			 }
			 catch(ArithmeticException e)
			 {
				 System.out.println("Arithmatic exception occred"+e);
			 }
			 finally
			 {
				 System.out.println("the program is sucessfully ");
			 }
	    }

}
