package practiseprogram1;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class SetDemo 
{
	public static void main(String[] args) 
	{
		Map<Integer,String> m=new HashMap<>();
		m.put(1, "Priyanka");
		m.put(2, "Nandini");
		m.put(3, "shubhangi");
		
		System.out.println("map :"+m);
		
		 Set<Integer> keys=m.keySet();
		System.out.println("Keys of map are");
		
		for(Integer key : keys)
		{
			System.out.println(key);
		}
		
	}

}
