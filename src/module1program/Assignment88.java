package module1program;

import java.util.HashMap;
import java.util.Map;

public class Assignment88
{
	public static void main(String[] args) 
	{
		  Map<Integer,String> m=new HashMap<>();
		  //put()
		  m.put(1, "deepa");
		  m.put(2, "rohit");
		  m.put(4, "C++"); 
		  System.out.println("result of Map"+m);
		  //putIfAbsent()
		  m.putIfAbsent(3, "cc");
		  System.out.println("result of Map"+m); 
		  Map<Integer,String> m2=new HashMap<>();
		  m2.put(7 , "HTML");
		  m2.put(9, "CSS");
		  
		  //putAll
		  m.putAll(m2);
		  System.out.println("After putAll()\n "+m); 
		  //equals
		  System.out.println("check both map are equals:--->" +m.equals(m2)); 
		  //remove
		  m.remove(2,"rohit");
		  System.out.println("after removing:"+m);
		  
		  //size
		  System.out.println("total size:-->"+m.size());
		  
		  
		  
		 
		
	}
	
}
