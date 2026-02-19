package module1program;
//reverse string program

public class Assignment33 
{
	public static void main(String[] args) 
	{
		String input="madam";
		String output="";
		
		for(int i=input.length()-1;i>=0;i--)//4-1=3
		{
			char c1=input.charAt(i);//otua
			output=output+c1;//o+t+u+a=otua
			 
		}
		System.out.println("Input is :"+input);
		System.out.println("Onput is :"+output);
		
		if(input.equals(output))
		{
			System.out.println("Yes Input is palindrome");
		}
		else
		{
			System.out.println("No Input is not palindrome");
		}
	}

}
/*
 * i=3,c1=o,output=o
 * i=2,c1=t,outpit=o+t=ot
 * i=1,c1=u,output=ot+u=otu
 * i=0,c1=a,output=otu+a=otua
 */