package module1program;

 
class M1
{
	void login()
	{
		System.out.println("Login using Email id");
	}	 
}

 public  class M2 extends M1
{
	  
	  void login(int a)
		{
			System.out.println("Login using mobile No");
		}
	public static void main(String[] args) 
	{
		M1 m5=new M2();
		{
			m5.login();
			 					}
		
	}
}


