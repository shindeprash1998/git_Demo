package module1program;
interface S1
{
	void method1();

}
interface S2 extends S1
{
	void method2();
}
public class InterfaceDemo1 implements S2
{
	public static void main(String[] args) 
	{
		InterfaceDemo1 i=new InterfaceDemo1();
		i.method1();
		i.method2();
	}
	 
	 
	public void method1()
	{
		 System.out.println("developer write logic 1&");
		
	}
 
	public void method2() 
	{
		 
		System.out.println("developer write logic 2&");
	}

}
