package module1program;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

//import java.util.Scanner;
//WAP to check person can vote only if he/she is 18 or above and should not vote if age is less.

public class Assignment91 
{
		
		public static void main(String[] args) 
		{
		   Map<Integer,String> map=new HashMap<>();
		   map.put(123, "prashant");
		   map.put(456, "depak");
		   // for (Map.Entry<Integer, String> entry : map.entrySet()) {
           //System.out.println("Key: " + entry.getKey() + 
             //      ", Value: " + entry.getValue());
	              
		 for(Map.Entry<Integer,String> entry :  map.entrySet())
		 {
			 System.out.println("key: " +entry.getKey()  );
			 System.out.println("value " +entry.getValue());
		 }
	    }

}
