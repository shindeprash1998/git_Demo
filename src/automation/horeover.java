package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
//import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class horeover
{
	public static void main(String[] args)
	{
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		Actions act=new Actions(driver);
		
		 WebElement e1=driver.findElement(By.xpath("//div[@aria-label='Fashion']"));
		
		act.moveToElement(e1).perform();
		
		
	}

}
