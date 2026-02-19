package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
//import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class doubleClick
{
	public static void main(String[] args)
	{
		ChromeDriver driver =new ChromeDriver();
		driver.get("https://demoqa.com/buttons");
		driver.manage().window().maximize();
		Actions a1=new Actions(driver);
		
		 WebElement e1=driver.findElement(By.xpath("//button[text()='Double Click Me']"));
		 a1.doubleClick(e1).perform();
		
		
		
	}

}
