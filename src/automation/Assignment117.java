package automation;

import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment117 
{
	public static void main(String[] args) 
	{
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.flipkart.com/");
		String s=driver.getCurrentUrl();
		System.out.println(s);
		
		driver.close();
		
	}

}
