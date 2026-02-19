package module1program;

import java.util.ArrayList;
import java.util.Iterator;

public class Assignment62
{
	 public static void main(String[] args)
	 {
		 ArrayList<String> list=new ArrayList<>();
		 list.add("apple");
		 list.add("banana");
		 list.add("apple");
		 list.add("Orange");
		 
		 System.out.println("Before remove list:"+list);
		 
		 Iterator<String> itr=list.iterator();
		 while(itr.hasNext())
		 {
			 if(itr.next().equals("apple"))
			 {
				 itr.remove();
			 }
			 		
		 }
		 System.out.println("After remove list:"+list);
		 
		 
		 
		
	}
}
