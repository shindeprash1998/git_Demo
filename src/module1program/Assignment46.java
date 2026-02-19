package module1program;
public class Assignment46 
{
	    public static void main(String[] args) 
	    {
	    	
	    	//split()
	    	
	    	String str="Java is easy to learn";
	    	String[] words=str.split(" ");
	    	 System.out.println("Using split():");
	    	 
	    	 for(String word : words)
	    	 {
	    		  System.out.println(word);
	    	 }
	    	 //Concat() method of string
	    	 String s1="hello";
	    	 String s2="world";
	    	 String result=s1.concat(s2);
	    	 System.out.println(result);
	    	 
	    	 //append()
	    	 
	    	 StringBuffer sb = new StringBuffer("Java");
	         sb.append(" Programming");
	         sb.append(" Language");
	         System.out.println(sb);


	    }
	}

	

		  
		 
	
