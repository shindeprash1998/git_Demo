package testngprograms;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnoationProfram2
{
	@Test
	public void testcase1()
	{
		System.out.println("Test case 1 executed");
	}
	@Test
	public void testcase2()
	{
		System.out.println("Test case 2 executed");
	}
	@BeforeSuite
	public void BS()
	{
		System.out.println("BeforeSuite executed");
	}
	@BeforeTest
	public void BT()
	{
		System.out.println("BeforeTest executed");
	}
	@BeforeClass
	public void BC()
	{
		System.out.println("BeforeClass executed");
	}


}
