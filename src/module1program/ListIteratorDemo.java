package module1program;

import java.util.ArrayList;
import java.util.ListIterator;

public class ListIteratorDemo
{
  public static void main(String[] args) 
  {
	
	  ArrayList<String> list=new ArrayList<>();
	  list.add("Jyoti");
	  list.add("Deepak");
	  list.add("Prashant");
	  
	  ListIterator<String> li=list.listIterator();
	  System.out.println("Forward direction travsrese:");
	  while(li.hasNext())
	  {
		  System.out.println(li.next());
	  }
	  System.out.println("Backword direction traverse:");
	  while(li.hasPrevious())
	  {
		  System.out.println(li.previous());
	  }
}
}
