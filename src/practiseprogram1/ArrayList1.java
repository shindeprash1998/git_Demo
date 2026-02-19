package practiseprogram1;

 
import java.util.ArrayList;

public class ArrayList1 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("rutiraj");
		a1.add("advik");
		System.out.println(a1);
		
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("anshika");
		a2.add("anisha");
		System.out.println(a2);
		
		boolean b1=a2.contains("anisha");
		System.out.println(b1);
		
		
		
	}

}
