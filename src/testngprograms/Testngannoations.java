package testngprograms;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testngannoations 
{
  @Test
  public void testcase1()
  {
	  System.out.println("test Case 1");
  }
  @BeforeSuite
  public void BS()
  {
	  System.out.println("test Case BS");
  }
  @BeforeTest
  public void BT()
  {
	  System.out.println("test Case BT");
  }
  @BeforeClass
  public void BC()
  {
	  System.out.println("test Case BC");
  }
  @BeforeMethod
  public void BM()
  {
	  System.out.println("test Case BM");
  }
  @AfterSuite
  public void AS()
  {
	  System.out.println("test Case AS");
  }
  @AfterTest
  public void AT()
  {
	  System.out.println("test Case AT");
  }
  @AfterClass
  public void AC()
  {
	  System.out.println("test Case AC");
  }
  @AfterMethod
  public void AM()
  {
	  System.out.println("test Case AM");
  }
  
  
}
