package testngprograms;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class One extends BaseClass
{

	@Test
	public void loginAmazon() throws InterruptedException
	{
		          
		 
		WebElement e1=driver.findElement(By.id("1"));
		e1.sendKeys("Prashant");
		Thread.sleep(2000);
		WebElement e2=driver.findElement(By.name("say hello"));
		Thread.sleep(2000);
		e2.sendKeys("welcome");
		System.out.println("One code ran sucessfully");
	}
}
