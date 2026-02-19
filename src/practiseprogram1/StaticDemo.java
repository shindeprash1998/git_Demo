 
package practiseprogram1;


public class StaticDemo 
    
{
	static void start()
	{
		System.out.println("this is 1 static method no need to create object of class");
	}
	static void end()
	{
		System.out.println("this is 2 static method no need to cretae object of class");
	}
	public void new1()
	{
		System.out.println("this is a concreate method we need to create a object of class for this ");
	}
	public static void main(String[] args) 
	{
		
		start();
		end();
		StaticDemo s=new StaticDemo();
		s.new1();
	}
}

