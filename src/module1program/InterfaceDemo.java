package module1program;

interface Animal
{
	void add();
	void sub();
}
class Dog implements  Animal
{ 
	public void add() 
	{
		 System.out.println("method 1");	
	}

	 
	public void sub()
    {
		System.out.println("method 2");
	}
	
}
public class InterfaceDemo 
{
	public static void main(String[] args)
	{
		Animal a1=new Dog();
		a1.add();
		a1.sub();
   }
	

}
