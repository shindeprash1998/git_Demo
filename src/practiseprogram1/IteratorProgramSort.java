package practiseprogram1;

import java.util.ArrayList;
//import java.util.Collection;
import java.util.Collections;
//import java.util.Iterator;

public class IteratorProgramSort 
{
	public static void main(String[] args) 
	{
		ArrayList<Integer> a1=new ArrayList<Integer>();
		a1.add(100);
		a1.add(500);
		a1.add(678);
		a1.add(400);
		a1.add(900);
		a1.add(648);
	 
		System.out.println("Before sorting list"+a1);
		
		Collections.sort(a1);
		System.out.println("After sorting:"+a1);
	//	Iterator<Integer> li=a1.iterator();
		//hasnext() //next()  //remove
	//	li.hasNext();
		
	}

}
