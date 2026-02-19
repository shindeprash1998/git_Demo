package module1program;

public class Assignment31 
{
	public static void main(String[] args)
	{
		String str="lali@gmail.com";
		 
		boolean result=str.matches("a-z");
		
		System.out.println("Valid Email:" +result);
		
		String text = "Welcome@@@to###Java!!!";
		String text1=text.replaceAll("[^a-zA-Z]", "");
        

        System.out.println("Cleaned Text: " + text1);
		
	}

}
