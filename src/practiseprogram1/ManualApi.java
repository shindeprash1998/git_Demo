package practiseprogram1;
class Automation
{
	final void login()
	{
		System.out.println("final method of parent class");
	}
}
public class ManualApi extends Automation
{
	void loginmob()
	{
		System.out.println("login with child mobile number");
		super.login();
	}
	public static void main(String[] args)
	{
	   ManualApi m1=new ManualApi();
	   m1.loginmob();
	}

}
