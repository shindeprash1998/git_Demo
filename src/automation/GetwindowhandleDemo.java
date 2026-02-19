package automation;

import java.util.Set;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class GetwindowhandleDemo 
{
	public static void main(String[] args) 
	{
		EdgeDriver driver=new EdgeDriver();
		driver.get("https://grotechminds.com/automate-me/");
		
		String parentid=driver.getWindowHandle();
		System.out.println(parentid);
		Set<String> parentchild =driver.getWindowHandles();
		System.out.println(parentchild);
		
		
	}

}
