package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.interactions.Actions;

public class rightclick 
{
	public static void main(String[] args) 
	{
		
		EdgeDriver driver=new EdgeDriver();
		
		driver.get("https://google.com");
		driver.manage().window().maximize();
		
		WebElement e1=driver.findElement(By.xpath("//a[text()='Gmail']"));
		Actions a1=new Actions(driver);
		a1.contextClick(e1).perform();
//		WebElement e1=driver.findElement(By.xpath("//a[@aria-label='Continue to Login']"));
//		 
//		e1.click();
//		
//		WebElement username=driver.findElement(By.id("username"));
//		username.sendKeys("shindeprash");
//		
//		WebElement password=driver.findElement(By.name("password"));
//		password.sendKeys("1234567");
		
		
		 
	}

}
