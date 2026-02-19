package testngprograms;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testngannoations2 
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
 
  @AfterMethod
  public void AM()
  {
	  System.out.println("test Case AM");
  }
  
  
}
