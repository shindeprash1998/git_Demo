package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Action;
//import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class movetoelement3
{
	public static void main(String[] args)
	{
		EdgeDriver driver =new EdgeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		Actions a1=new Actions(driver);
		
		WebElement e1=driver.findElement(By.xpath("//a[normalize-space()='Fashion']"));
		e1.click();
		WebElement e2=driver.findElement(By.xpath("//span[@class='sl-sobe-carousel-sub-card-title'][1]"));
		e2.click();
		
	}

}
