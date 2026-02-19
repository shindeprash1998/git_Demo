package module1program;

abstract class ABC
{
	abstract void show();  //Abstract method
	
	void get()
	{
		System.out.println("this is non abstract class");
	}
}
class B9 extends ABC
{

	 
	void show() 
	{
		 System.out.println("this implementation of abstarct method");
		
	}
	
}

public class AbstractDemo 
{
	public static void main(String[] args) 
	{
		B9 b1=new B9();
		b1.show();
		b1.get();
		
	}

}
