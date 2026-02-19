package automation;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class linkpresent2 
{
	public static void main(String[] args) throws InterruptedException 
	{
		
		ChromeDriver driver=new ChromeDriver();
		
		driver.get("https://www.google.com/");
	    driver.manage().window().maximize();
	   List<WebElement> e1= driver.findElements(By.tagName("a"));
	   
	    int count=e1.size();
	    System.out.println(count);
	    
	    for(int i=0;i<count;i++)
	    {
	    WebElement first=  e1.get(i);
	   String url= first.getAttribute("href");
	   String text=first.getText();
	    System.out.println(url);
	    System.out.println(text);
	    }
	}
}