package automation;



import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment126 {

	public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/select-menu");
		Thread.sleep(4000);
		driver.findElement(By.xpath("//div[text()='Select Option']")).click();
		Thread.sleep(4000);
		driver.findElement(By.xpath("//div[text()='Group 2, option 1']")).click();
		 
		 

	}

}
