package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LunchBrowse 
{
	public static void main(String[] args) 
	{
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
		 
		driver.manage().window().maximize();
		
		WebElement e1=driver.findElement(By.xpath("//a[text()='About']"));
		e1.click();
	}

}
