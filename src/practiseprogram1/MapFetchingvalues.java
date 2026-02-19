package practiseprogram1;

 
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
 

public class MapFetchingvalues 
{
	public static void main(String[] args) 
	{
		Map<Integer,String> m=new HashMap<>();
		m.put(1, "Priyanka");
		m.put(2, "Nandini");
		m.put(3, "shubhangi");
		
		System.out.println("map :"+m);
		
		Set<Entry<Integer,String>> entries=m.entrySet();
		System.out.println("Key values pairs fetching");
		for(Map.Entry<Integer, String> entry :entries)
		{
			System.out.println(entry.getKey() + "=" +entry.getValue());
		}
		
	 
	}
	//

}
