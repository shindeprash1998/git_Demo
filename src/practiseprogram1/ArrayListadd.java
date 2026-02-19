package practiseprogram1;

import java.util.ArrayList;
 

public class ArrayListadd 
{
 
	public static void main(String[] args) 
	{
		ArrayList<String> List1=new ArrayList<String>();
		List1.add("Apple");
		List1.add("Banana");
		List1.add("Orange");
		List1.add("Mango");
		
		ArrayList<String> List2=new ArrayList<String>();
		List1.add("Chiku");
		List1.add("random");
		List1.add("Orange");
		List1.add("mango");
		
		 
		//contains
		System.out.println("Does List1 contain apple:-> "+List1.contains("Apple"));
		
		//containsAll
		System.out.println("Does all element of list1 present in list2:" +List1.containsAll(List2));
		
		 
	 
	}

}
