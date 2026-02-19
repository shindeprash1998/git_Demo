package module1program;

public class Assignment8 
{
	public static void main(String[] args) 
	{
		int a=100,b=20,c=30;
//		if(a>b && b<c)//T && T=T
//		{
//			System.out.println("1");//1
//		}
//		if(a>c && b>a)//T && F=F
//		{
//			System.out.println("2");
//		}
//		if(c>b && b<a)//T && T=T
//		{
//			System.out.println("3");//3
//		}
//		
//		else
//		{
//			System.out.println("Wrong decision");
//		}
		
		if(a>c || b<c)//T || T=T
		{
			System.out.println("1");//1
		}
		if(c>b || b>a)//T || F=T
		{
			System.out.println("2");//2
		}
		if(b>c || a>c)//F||T=T
		{
			System.out.println("3");//3
		}
		else
		{
			System.out.println("wrong input");
		}
    }

}
