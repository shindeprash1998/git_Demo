package practiseprogram1;

class ABC
{
	ABC()
	{
		System.out.println("this parent class constructor");
	}
}


public class Super extends ABC
{
	Super()
	{
          super();
          System.out.println("this child class constructor");
   
	}
	void add()
	{
		System.out.println("welcome");
	}
	public static void main(String[] args) 
	{
		Super s=new Super();
		s.add();
	}
}
