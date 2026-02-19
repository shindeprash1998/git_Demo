package automation;

//import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class XpathDemo2 
{
	public static void main(String[] args) throws InterruptedException 
	{
		EdgeDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		//driver.navigate().refresh();
		WebElement e1=driver.findElement(By.id("twotabsearchtextbox"));
		e1.sendKeys("toyes");
		e1.sendKeys(Keys.ARROW_DOWN);
		e1.click();
        Thread.sleep(2000);
		e1.sendKeys(Keys.ENTER);
		//driver.findElement(By.xpath("//input[@id='nav-search-submit-button']")).click();
		
		
	 
		
		
		 
		
	}

}
