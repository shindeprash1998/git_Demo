package automation;

//import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Isdisplyed 
{
	public static void main(String[] args) throws InterruptedException 
	{
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("file:///C:/Users/hp/Downloads/learningHTML1.html");
	    driver.manage().window().maximize();
	    WebElement e1=driver.findElement(By.xpath("//input[@name='name1']"));
	    if(e1.isSelected())
	    {
	    	System.out.println("already selected do not select it");
	    }
	    else
	    {
	    	System.out.println("if not already selected select and its got selected see ");
	    	e1.click();
	    }
	    Thread.sleep(1000);
	    e1.click();
	    
	   WebElement e2= driver.findElement(By.partialLinkText("know"));
	   e2.click();
	    
	    }
	
}