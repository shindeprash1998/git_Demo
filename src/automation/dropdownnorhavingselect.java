package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Action;
//import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class dropdownnorhavingselect
{
	public static void main(String[] args) throws InterruptedException
	{
		EdgeDriver driver =new EdgeDriver();
		driver.get("https://demoqa.com/select-menu");
		driver.manage().window().maximize();
		Actions a1=new Actions(driver);
		
		WebElement e1=driver.findElement(By.xpath("//div[text()='Select Option']"));
		e1.click();
		 Thread.sleep(2000);
		 driver.findElement(By.xpath("//div[text()='Group 1, option 1']")).click();
		
	}

}
