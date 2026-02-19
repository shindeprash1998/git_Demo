package practiseprogram1;

import java.util.ArrayList;
import java.util.ListIterator;


public class ListIteratorProgram2 {

	public static void main(String[] args) 
	{
		 
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("ABC");
		a1.add("ZAC");
		a1.add("PQR");
	 
		 System.out.println("Original List:" +a1);
		 
		 //Forword Direction
		 ListIterator<String> li=a1.listIterator();
		 System.out.println("travserse in forword direction:--");
		 while(li.hasNext())
		 {
			System.out.println(li.next());
		 }
		 
		 //Backword direction
		 System.out.println("Backward Iteration:");
		  
		 while(li.hasPrevious())
		 {
			 System.out.println(li.previous());
		 }
		 
		 
		 
		 
		 
		 
		

	}

}
