package module1program;

  class Parent 
{
	static void add()
	{
		System.out.println("1 static method");
	}
	static void sub()
	{
		System.out.println("2 static method");
	}
	
	void show()
	{
		System.out.println("1 Non static method ");
	}
	void display()
	{
		System.out.println("2 Non static method");
	}
}	
	
class Child5 extends Parent
	{
		static void childStatic1() {
	        System.out.println("Child Static Method 1");
	    }

	    static void childStatic2() {
	        System.out.println("Child Static Method 2");
	    }

	    // Non-static methods
	    void childNonStatic1() {
	        System.out.println("Child Non-Static Method 1");
	    }

	    void childNonStatic2() {
	        System.out.println("Child Non-Static Method 2");
	    }
	}
public class StaticNonStaticDemo 
{
		//calling static method
		 
		 public static void main(String[] args)
		 {
			
			 Parent.add();
			 Parent.sub();
			 Child5.childStatic1();
			 Child5.childStatic2();
			 
			 Child5 c5=new Child5();
				c5.show();
			    c5.display();
			    c5.childNonStatic1();
			    c5.childNonStatic2();				 
				           
					 
			    
			    
		 }
}
		 
		
		
		
	

  
