package testngprograms;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Two extends BaseClass
{

	@Test
	public void loginSearchingproduct() throws InterruptedException
	{
		Thread.sleep(2000);
	  WebElement e3=driver.findElement(By.id("3"));
	  e3.sendKeys("1234");
	  Thread.sleep(2000);
	  driver.findElement(By.xpath("//input[@name='fname']")).sendKeys("shinde");
	  System.out.println("Two code ran sucessfully");
}
}

