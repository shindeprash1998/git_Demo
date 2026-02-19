package practiseprogram1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class UpcastingDemo {

	public static void main(String[] args) 
	{
		 
		ArrayList<String> list=new ArrayList<>();
		list.add("deepa");
		list.add("ruturaj");
		list.add("ranveer");
		list.add("mahesh");
		System.out.println("Original ArrayList--> "+list);
		
		//clone Array List
		
		ArrayList<String> list2=(ArrayList<String>) list.clone();
		System.out.println("Cloned List: " + list2);
		
		//equals
		System.out.println("Is both the array are same?--->" +list.equals(list2));
		
		//lastIndexOf
		System.out.println(list.lastIndexOf("mahesh"));
		
		
		
		
		
	 
		
		 

	}

}
