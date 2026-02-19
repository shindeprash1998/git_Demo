package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
//import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class horeover2
{
	public static void main(String[] args)
	{
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
	   WebElement input= driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")); 
	   input.sendKeys("apple gift" +Keys.ENTER);
	  // driver.findElement(By.xpath("//span[normalize-space()='gift card']")).click();
	   
		
		
	}

}
