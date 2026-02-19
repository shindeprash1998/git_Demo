package module1program;

 class Parentclass
{
	void Parent()
	{
		System.out.println("Parent class");
	}
}
 
 class Child extends Parentclass
 {
	 void child()
	 {
		 System.out.println("child1 class");
	 }
 }
 
 class Child2 extends Child
 {
	 void child2()
	 {
		 System.out.println("child2 class");
	 }
 }
 
 public class MultilevelInheritance
 {
	 public static void main(String[] args) 
	 {
		 Child2 c2=new Child2();
		 c2.Parent();
		 c2.child();
		 c2.child2();
		 
	}
 }



