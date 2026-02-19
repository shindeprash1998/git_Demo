package module1program;

class Add
{
	Add()
	{
		System.out.println("Constuctor 1 Add");
	}
}
class Sub extends Add
{
	Sub()
	{
		super();
		System.out.println("Constuctor 2 sub ");
	}
}

public class P3 extends Sub
{
   P3()
   {
	   super();
	   System.out.println("Constuctor 3");
   }
   public static void main(String[] args) 
   {
	 //  P3 p1=new P3();
	
   }
}
