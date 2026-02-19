package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RedBus 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeOptions cp=new ChromeOptions();
		
	
		cp.addArguments("--start-maximized");
		WebDriver driver=new ChromeDriver(cp);
		driver.get("https://www.redbus.in");
	WebElement wd=driver.findElement(By.xpath("//div[contains(@class,'srcDestWrapper___fe1a27')]"));
	wd.click();
	//WebDriverWait  ww=new WebDriverWait((WebDriver) wd, Duration.ofSeconds(30));
	Thread.sleep(4000);
	WebElement searchtextboxelement=driver.switchTo().activeElement();//give us that textbox
	searchtextboxelement.sendKeys("Mumbai");
	 
		 
		 
		
	}

}
