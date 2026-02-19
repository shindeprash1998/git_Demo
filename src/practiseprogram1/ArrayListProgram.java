package practiseprogram1;

import java.util.ArrayList;

public class ArrayListProgram 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("hello");
		a1.add("shinde");
	    a1.add(1, "deepak");
		System.out.println(a1);
		ArrayList<String> a2=new ArrayList<String>();
		a2.add("milan");
		a2.add("anshika");
		a2.remove(1);
		System.out.println(a2);
		
		boolean b1=a2.contains("milan");
		System.out.println(b1);
		boolean s2=a2.removeAll(a2);
		System.out.println(s2);
		boolean d2=a2.isEmpty();
		System.out.println(d2);
	}

}
