package module1program;

public class N2 implements N1
{

  public void method1()
  {
	  System.out.println("delveoper write logic 1");
  }
  public void method2()
  {
	  System.out.println("delveoper write logic 2");
  }
  public static void main(String[] args) 
  {
	
	  N1 n=new N2();
	  n.method1();
	  n.method2();
}
	
}
