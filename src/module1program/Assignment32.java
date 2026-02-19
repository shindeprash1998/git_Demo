package module1program;

public class Assignment32 
{
	
	public static void main(String[] args) 
	{
		 String Input="auto";
		 String Output="";
		 
		 for(int i=Input.length()-1;i>=0;i--)
		 {
			 char c1=Input.charAt(i);
			 Output=Output+c1;
		 }
		 System.out.println("Input is :"+Input);
		 System.out.println("Output is :"+Output);
		 
		
	}

}
