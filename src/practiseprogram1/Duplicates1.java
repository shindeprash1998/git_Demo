package practiseprogram1;
 
public class Duplicates1 
{
	public static void main(String[] args)
	{
	 
		 String input="prashant";
		 String output="";
		 
		 for(int i=input.length()-1;i>=0;i--)
		 {
			 char c1=input.charAt(i);
			 output=output+c1;
			 
		 }
		 System.out.println("Input is:"+input);
		 System.out.println("output is:"+output);
		
	}

}
