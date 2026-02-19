package automation;
//Assignment 132
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.interactions.Actions;

public class rightclickDoesnotworkF12 
{
	public static void main(String[] args) throws InterruptedException 
	{
		
		EdgeDriver driver=new EdgeDriver();
		
		driver.get("https://retail.sbi.bank.in/retail/login.htm");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		 
	WebElement e1=driver.findElement(By.xpath("//a[@aria-label='Continue to Login']"));
	 
	e1.click();
	Thread.sleep(2000);
	WebElement username=driver.findElement(By.id("username"));
	username.sendKeys("shindeprash");
	Thread.sleep(2000);
	WebElement password=driver.findElement(By.name("password"));
	password.sendKeys("1234567");
		
		
		 
	}

}
