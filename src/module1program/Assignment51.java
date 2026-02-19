package module1program;
//this calling statement program
public class Assignment51
{
	Assignment51()
	{
		this(100);
		System.out.println("this is 1 con");
	
	}
	Assignment51(int a)
	{
		this("jeevan");
		System.out.println("this is 2 con");
	}
	Assignment51(String b)
	{
		System.out.println("this is 3 con");
	}
	public static void main(String[] args) 
	{
		
		new Assignment51();
	}
}
