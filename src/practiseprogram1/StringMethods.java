package practiseprogram1;

public class StringMethods 
{
	public static void main(String[] args)
	{
		String str="prashant";
		
		//System.out.println(str.concat("Shinde"));
    	//	int size=str.length();
		//System.out.println(size);
		String b="manual";
		//System.out.println(b.charAt(3));
		System.out.println(str.toLowerCase());
		System.out.println(str.toUpperCase());
		System.out.println(b.equals("manual"));
		System.out.println(b.equalsIgnoreCase("Manual"));
		System.out.println(b.contains("ual"));
		System.out.println(b.isEmpty());
		System.out.println(b.trim());
	}

}
