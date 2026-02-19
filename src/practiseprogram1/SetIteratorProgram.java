package practiseprogram1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetIteratorProgram 
{
	public static void main(String[] args) 
	{
		 Set<String> s1=new HashSet<>();
		 s1.add("Deepak");
		 s1.add("Shinde");
		 s1.add("jeevan");
		 
		 System.out.println("Set list:"+s1);
		 System.out.println("Iterating elements of Set:");
		 Iterator<String> li=s1.iterator();
		 while(li.hasNext())
		 {
			 System.out.println(li.next());
		 }
		 
		
	}

}
