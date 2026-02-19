package practiseprogram1;

public class SIB 
{
	static
	{
		System.out.println("SIB 1");
	}
	{
		System.out.println("IIB block");
	}
	
	static
	{
		System.out.println("SIB 2");
	}
	static
	{
		System.out.println("SIB 3");
	}
	static
	{
		System.out.println("SIB 4");
	}
	public static void main(String[] args)
	{
		System.out.println("Main method");
		SIB s1=new SIB();
		
	}

}
