package module1program;

import java.util.Arrays;

public class Assignment44 
{
	public static void main(String[] args) 
	{
		 
			String a="angel";
			String b="angle";
			
			if(a.length()!=b.length())
			{
				System.out.println("Not Anagram since the length of the Strings are not same");
			}
			else
			{
			char [] c1=	a.toCharArray();
			char [] c2=	b.toCharArray();
				
			Arrays.sort(c1);
			Arrays.sort(c2);
			System.out.println(Arrays.toString(c1));
			System.out.println(Arrays.toString(c2));
			
			if(Arrays.equals(c1, c2))
			{
				System.out.println("It is an ANagram");
			}
			else
			{
				System.out.println("It is NOT an ANagram");

			}
			
		
				
			}
			
				
				
			}
		
		
		   
		  
		 
	}
