package module1program;

class Father
{
	 void poly()
	 {
		 System.out.println("this is father having two child");
	 }
}

class FirstSon extends Father
{
	void poly()
	{
		System.out.println("this is FirstSon of father");
	}
}

class SecondSon extends Father
{
	void poly()
	{
		System.out.println("this is secondSon of father");
	}
}
public class PolymorphismDemo {

    public static void main(String[] args) {

       Father f;
       f=new FirstSon();
       f.poly();
       
       f=new SecondSon();
       f.poly();
    }
}
