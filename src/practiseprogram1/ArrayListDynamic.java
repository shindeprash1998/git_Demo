package practiseprogram1;

import java.util.ArrayList;

public class ArrayListDynamic 
{
	public static void main(String[] args) 
	{
		ArrayList<String> a1=new ArrayList<String>();
		a1.add("hello");
		a1.add("shinde");
	    a1.add(1, "deepak");
	    a1.add(1, "prashant");
	    a1.add(1, "dipali");
		System.out.println("ArrayList elements:"+a1);
		System.out.println("Size of arrayList is:-->"+a1.size());
		
		a1.add("suraj");
		a1.add("dipali");
		System.out.println("After adding element to list"+a1);
		System.out.println("After added element Size of arrayList is:-->"+a1.size());
		
		 
	}

}
