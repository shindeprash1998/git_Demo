package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggesion 
{
	public static void main(String[] args) throws InterruptedException 
	{
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
	    driver.manage().window().maximize();
	    WebElement e1=driver.findElement(By.id("APjFqb"));
	    
	    boolean b1=e1.isDisplayed();
	    boolean b2=e1.isEnabled();
	    System.out.println(b1);
	    System.out.println(b2);
	    
	    if(e1.isDisplayed() && e1.isEnabled())
	    {
	    e1.sendKeys("India");
	    }
	    
	    Thread.sleep(1000);
	    
	   List<WebElement> list =driver.findElements(By.xpath("//div[@class='OBMEnb']/ul/li"));
	   list.get(5).click();
	
	    }
	
}