package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment115 {

	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		List<WebElement> e1=driver.findElements(By.tagName("a"));
		for(WebElement links : e1)
		{
			String t1=links.getText();
			if(!t1.isEmpty())
			{
				System.out.println(t1);
			}
		}
		System.out.println("total links:"+e1.size());
		

	}

}
