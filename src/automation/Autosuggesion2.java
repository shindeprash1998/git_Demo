package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Autosuggesion2 
{
	public static void main(String[] args) throws InterruptedException 
	{
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
	    driver.manage().window().maximize();
	    WebElement e1=driver.findElement(By.xpath("//input[@class='lNPl8b']"));
	    e1.sendKeys("shoes");
	    Thread.sleep(1000);
	   List<WebElement> list= driver.findElements(By.xpath("//ul[@class='GZVzXz GFxnd4 zWhq_n']/li"));
	   list.get(1).click();	   
	}
}