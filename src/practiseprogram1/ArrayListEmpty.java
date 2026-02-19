package practiseprogram1;

import java.util.ArrayList;
//import java.util.Collection;

public class ArrayListEmpty 
{
 
	public static void main(String[] args) 
	{
		ArrayList<String> List1=new ArrayList<String>();
		List1.add("Prashant");
		List1.add("Deepak");
		
	boolean b1= List1.isEmpty();
	 
		System.out.println("After merge final list "+List1);
		System.out.println(b1);
		
		
	}

}
