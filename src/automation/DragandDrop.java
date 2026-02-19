package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Action;
//import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class DragandDrop
{
	public static void main(String[] args) throws InterruptedException
	{
		EdgeDriver driver =new EdgeDriver();
		driver.get("https://grotechminds.com/drag-and-drop/");
		driver.manage().window().maximize();
		 
		
		WebElement source= driver.findElement(By.id("drag2"));
		WebElement target=driver.findElement(By.xpath("//div[@ondrop='drop(event)'][@id='div2']"));
		WebElement origion=driver.findElement(By.xpath("//div[@id='container-1']"));
		 
		Actions a1=new Actions(driver);
		a1.dragAndDrop(source, target).perform();
		Thread.sleep(2000);
		//drag back to the original position
		a1.dragAndDrop(source,origion).perform();
	}

}
