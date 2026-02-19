package practiseprogram1;

 

public class ReverseAsItis2 
{
	public static void main(String[] args) 
	{
		 
		 String input="I love programming";
		 String[] words=input.split(" ");
		 
		 for(String word : words)
		 {
			 for(int i=word.length()-1;i>=0;i--)
			 {
				 System.out.print(word.charAt(i));
			 }
		 }
		 System.out.print(" ");
		 
}
}

