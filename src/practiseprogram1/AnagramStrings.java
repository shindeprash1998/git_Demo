package practiseprogram1;

import java.util.Arrays;

public class AnagramStrings 
{
	public static void main(String[] args) 
	{
		String s1="angle";
		String s2="oeraw";
		
		if(s1.length()!=s2.length())
		{
			System.out.println("String are not anaggrams");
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
			{
				System.out.println("yes string are anagrams");
			}
			else
			{
				System.out.println("no string are not anagrams");
			}
		}
	}

}
