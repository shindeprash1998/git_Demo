package practiseprogram1;

import java.util.ArrayList;
 

public class ArrayListremove 
{
 
	public static void main(String[] args) 
	{
		ArrayList<String> List1=new ArrayList<String>();
		List1.add("Apple");
		List1.add("Banana");
		List1.add("Orange");
		List1.add("Mango");
		
	
		//System.out.println("Before List:"+List1);
		//remove method of arrayList
		// List1.remove("Banana");
		 //System.out.println("After remove(object): " + List1);
		
		System.out.println("Before List:"+List1);
		//remove method of arrayList
		 List1.remove(2);
		 System.out.println("After remove(object): " + List1);
		 
		 ArrayList<String> list2 = new ArrayList<>();
	        list2.add("Apple");
	        list2.add("Orange");
	        System.out.println("List2:"+list2);
	        
	       list2.removeAll(list2);
	       System.out.println(list2);
		 
		 
	 
	}

}
