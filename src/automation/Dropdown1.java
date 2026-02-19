package automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown1 
{
	public static void main(String[] args) 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://www.amazon.in");
		
		WebElement e1=driver.findElement(By.xpath("//select[@id='searchDropdownBox']"));
		Select s=new Select(e1);
		s.selectByIndex(2);
	}
	

}
