package module1program;

 public class Assignment23 
{
	 static void add()
		{
			System.out.println("Adding");
		}
		
	}
	   class ChildProgram1 extends Assignment23
	{
		static void div()
		{
			System.out.println("Divide");
		}
		public static void main(String[] args) 
		{
			div();
			add();
			
		}
 }
