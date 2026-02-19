package automation;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment113 {

	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		String s2=driver.getTitle();
		System.out.println(s2);
		String s1=driver.getCurrentUrl();
		System.out.println(s1);
		
		List<WebElement> e1=driver.findElements(By.tagName("a"));
		System.out.println("total link present:"+e1.size());
		
		for(WebElement link :e1)
		{
			String name=link.getText();
			System.out.println(name);
		}
		
		
		//driver.quit();
		
	

	}

}
