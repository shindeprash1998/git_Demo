package practiseprogram1;

import java.util.ArrayList;
import java.util.Collection;

public class MergetwoArrayList 
{
	static void mergeCollectionList(Collection<String> c1, Collection<String> c2)
	{
		c1.addAll(c2);
	}
	public static void main(String[] args) 
	{
		ArrayList<String> List1=new ArrayList<String>();
		List1.add("Prashant");
		List1.add("Deepak");
		
		ArrayList<String> List2=new ArrayList<>();
		List2.add("Gayatri");
		List2.add("Dipika");
		
		System.out.println("Before Merge");
		System.out.println("First List:-->"+List1);
		System.out.println("Second List:-->"+List2);
		
		
		mergeCollectionList(List1,List2);
		System.out.println("After merge");
		System.out.println("After merge final list "+List1);
		
		
	}

}
