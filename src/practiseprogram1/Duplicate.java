package practiseprogram1;
import java.util.*;
public class Duplicate 
{
	public static void main(String[] args)
	{
		 String str="prashantshinde";
	        
	        Set<Character> seen=new HashSet<>();//Stores characters that have already appeared
	        Set<Character> duplicates=new HashSet<>();//Stores characters that appear more than once
	        
	        for(char c : str.toCharArray())//converts the string into a character array[p,r,a,s,h,a,n,t,s,h,i,n,d,e]
	        {
	            if(!seen.add(c))
	            {
	                duplicates.add(c);
	            }
	        }
	        System.out.println("Duplicates char:" +duplicates);
	        System.out.println("total duplicates count:"+duplicates.size());
	        
	    }
	}