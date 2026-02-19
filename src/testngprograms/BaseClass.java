package testngprograms;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseClass 
{
	WebDriver driver;
    @Parameters("browser")
	@BeforeMethod
	public void browserLunch(String nameofBrowser)
	{
    	if(nameofBrowser.equals("Chrome"))
    	{
    		driver=new ChromeDriver();
    	}
       	if(nameofBrowser.equals("edge"))
    	{
    		driver=new EdgeDriver();
    	}
		 
       	driver.get("file:///C:/Users/hp/Downloads/learningHTML1.html");
		driver.manage().window().maximize();
		System.out.println("Browser Lunch");
	}
	@AfterMethod
	public void browserQuit()
	{
		driver.quit();
		System.out.println("Browser Quit");
		
	}
}
