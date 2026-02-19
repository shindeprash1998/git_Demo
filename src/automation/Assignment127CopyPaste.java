package automation;

//import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment127CopyPaste 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://grotechminds.com/registration/");
		driver.manage().window().maximize();
		WebElement firstname=driver.findElement(By.id("fname"));
		firstname.sendKeys("Prashant");
		Thread.sleep(2000);
		firstname.sendKeys(Keys.CONTROL+"a");
		Thread.sleep(2000);
		firstname.sendKeys(Keys.CONTROL+"c");
		Thread.sleep(1000);
		
		WebElement lname=driver.findElement(By.id("lname"));
		lname.sendKeys(Keys.CONTROL+"v");
		
		 
		
		 
		
	}

}
