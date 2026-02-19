package module1program;
public class Assignment45 
{
	    public static void main(String[] args) 
	    {

	        String str = "Hello World! 123 @Java";
	        
	        int totalChars = str.length();
	        int alphabets = 0;
	        int digits = 0;
	        int spaces = 0;
	        int specialChars = 0;

	        for (int i = 0; i < str.length(); i++) 
	        {

	            char ch = str.charAt(i);

	            if (Character.isLetter(ch))
	            {
	                alphabets++;
	            }
	            else if (Character.isDigit(ch)) 
	            {
	                digits++;
	            }
	            else if (ch == ' ') 
	            {
	                spaces++;
	            }
	            else 
	            {
	                specialChars++;
	            }
	        }

	        System.out.println("Total characters : " + totalChars);
	        System.out.println("Alphabets        : " + alphabets);
	        System.out.println("Digits           : " + digits);
	        System.out.println("Spaces           : " + spaces);
	        System.out.println("Special characters: " + specialChars);
	    }
	}

	

		  
		 
	
