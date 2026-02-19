package module1program;

	public class AutomationTestingJava
	{
		
		AutomationTestingJava()
		{
			this(100);
			System.out.println("This is Constructor 1");
		}
		AutomationTestingJava(int a)
		{
			this("Ram");
			System.out.println("This is Constructor 2");
		}
		AutomationTestingJava(String a)
		{
			this('X');
			System.out.println("This is Constructor 3");
		}
		AutomationTestingJava(char a)
		{
			System.out.println("This is Constructor 4");
		}
		AutomationTestingJava(boolean a,String b)
		{
			this();
			System.out.println("This is Constructor 5");
		}
		public static void main(String[] args) 
		{
			new AutomationTestingJava(true,"Selenium");

		}
	}
	


