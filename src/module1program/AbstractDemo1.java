package module1program;
abstract class K1
{
	abstract void  method1();
	abstract void  method2();
	static void method3()
	{
		System.out.println("this is static method block");
	}
	void methods4()
	{
		System.out.println("this is non static method  block");
	}
	
}

abstract class K2 extends K1
{
	abstract void method5();
	abstract void method6();
	
}


public class AbstractDemo1 extends K2
{

	public static void main(String[] args)
	{
	
		
		AbstractDemo1 a1=new AbstractDemo1();
	
		a1.method1();
		a1.method2();
		a1.method5();
		a1.method6();
		method3();
		a1.methods4();
		
	}

	 
	void method5()
	{
		 System.out.println("this is method 5 block");
		
	}

	 
	void method6() 
	{
		 System.out.println("this is method 6 block");
		
	}

 
	void method1() 
	{
		 
		System.out.println("this is method 1 block");
	}

	 
	void method2() 
	{
		System.out.println("this is method 2 block");
		 
		
	}

}
