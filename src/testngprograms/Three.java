package testngprograms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class Three extends BaseClass
{

	@Test
	public void loginSearchingaddingtocart() throws InterruptedException
	{
		WebElement e1=	driver.findElement(By.xpath("//input[@type='radio'][1]"));
		Thread.sleep(2000);
		e1.click();	
		System.out.println("Three code ran sucessfully");
	}
}
