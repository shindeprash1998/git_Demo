package module1program;

class A
{
	void show()
	{
		System.out.println("1 method");
	}

}
class B extends A
{
	void get()
	{
		System.out.println("2 method");
	}
}
public class C
{
	public static void main(String[] args) 
	{
		B b1=new B();
		b1.get();
		b1.show();
		
	}
}
