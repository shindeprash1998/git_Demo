package practiseprogram1;

import java.util.Arrays;

public class Demo 
{
	public static void main(String[] args)
	{
		String s1="Prashant";
		String s2="Prashant";
		
		if(s1.length()!=s2.length())
		{
			System.out.println("Not the anagram string");
		}
		else
		{
			char[] c1=s1.toCharArray();
			char[] c2=s2.toCharArray();
			
			Arrays.sort(c1);
			Arrays.sort(c2);
			System.out.println(Arrays.toString(c1));
			System.out.println(Arrays.toString(c2));
			if(Arrays.equals(c1, c2))
			//if(Arrays.equals(c1, c2))//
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
