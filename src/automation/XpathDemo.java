package automation;

//import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathDemo 
{
	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/hp/Downloads/learningHTML1.html");
		driver.manage().window().maximize();
		driver.findElement(By.id("1")).sendKeys("Prashant");
		Thread.sleep(1000);
		driver.findElement(By.name("say hello")).sendKeys("welcome");
		System.out.println("code ran sucessfully");
		
		 
		
	}

}
