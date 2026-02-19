package testngprograms;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnoationProfram
{
	 @BeforeMethod
	 public void browserLunch()
	 {
		 System.out.println("Browser Lunched");
	 }
	 @AfterMethod
	 public void browserQUit()
	 {
		 System.out.println("browserQUit");
	 }
	@Test
	public void logintoAmazon()
	{
		System.out.println("login to amazon");
	}
	@Test
	public void SignIn()
	{
		System.out.println("Sign-In");
	}
	@Test
	public void Resistertologin()
	{
		System.out.println("Register");
	}




}
