package practiseprogram1;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
 

public class SetDemo2 
{
	public static void main(String[] args) 
	{
		Map<Integer,String> m=new HashMap<>();
		m.put(1, "Priyanka");
		m.put(2, "Nandini");
		m.put(3, "shubhangi");
		
		System.out.println("map :"+m);
		
		Collection<String> values=m.values();
		System.out.println("fetch the values:");
		for(String value :values)
		{
			System.out.println(value);
			
		}
		
	}

}
