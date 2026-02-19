package module1program;

public class Assignment11
{
	//Constructor overloading
	
	Assignment11()
	{
		System.out.println("Default Constructor Called");
	}
	Assignment11(int a)
	{
		System.out.println("Paramterized constoctor:"+a);
	}
   
	//non static method
	void display()
	{
		System.out.println("Non-static display() called");
	}
	void display(String msg)
	{
		System.out.println("Non-static display(String) called: " + msg);
	}
	//static method
	static void show()
	{
		System.out.println("Static show() called");
	}
	static void show(int x)
	{
		System.out.println("Static show(int) called: x = " + x);
	}
	
	//main method
	public static void main(String[] args) 
	{
		//constructor  call
		Assignment11 a1=new Assignment11();
		//non static method
		a1.display();
		a1.display("prashant");
		
		//static method call
		Assignment11.show();
		Assignment11.show(2);
		
	}
	
}
