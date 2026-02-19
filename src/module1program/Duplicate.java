package module1program;

public class Duplicate 
{

	public static void main(String[] args) 
	{
		String str=new String("automation");
		int count=0;
		char[] ch=str.toCharArray();
		
		for(int i=1;i<ch.length;i++)
		{
			for(int j=i+1;j<ch.length;j++)
			{
				if(ch[i]==ch[j])
				{
					System.out.println("Duplicates found in string: "+ch[j]);
					count++;
				}
			}
		}
		System.out.println("duplicates char count is:"+count);
		
	}
		

}



