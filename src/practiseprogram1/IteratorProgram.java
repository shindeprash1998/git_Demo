package practiseprogram1;

import java.util.ArrayList;

import java.util.Iterator;

public class IteratorProgram 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("hello");
		a1.add("shinde");
		a1.add("Deepak");
		a1.add("Dipika");
	 
		System.out.println(a1);
		Iterator<String> li=a1.iterator();
		//hasnext() //next()  //remove
		li.hasNext();
		
	}

}
