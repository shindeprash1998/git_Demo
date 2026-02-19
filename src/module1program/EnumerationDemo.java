package module1program;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerationDemo 
{
	public static void main(String[
	                               ] args) 
	{
		
		Vector<String> v1=new Vector<>();
		v1.add("Jay");
		v1.add("shiv");
		
		Enumeration<String> en=v1.elements();
		while(en.hasMoreElements())
		{
			System.out.println(en.nextElement());
		}
		
	}

}
