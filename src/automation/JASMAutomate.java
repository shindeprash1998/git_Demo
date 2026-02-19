package automation;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class JASMAutomate 
{
 public static void main(String[] args) throws InterruptedException 
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("file:///C:/Users/hp/Downloads/learningHTML1.html");
		driver.manage().window().maximize();
		WebElement e1=driver.findElement(By.xpath("/html/body/input[1]"));
		e1.sendKeys("shindeprashant8421");
		Thread.sleep(4000);
		WebElement e2=driver.findElement(By.xpath("/html/body/input[2]"));
		e2.sendKeys("good choice");
		Thread.sleep(4000);
		WebElement e3=driver.findElement(By.xpath("/html/body/input[3]"));
		e3.sendKeys("12345");
		Thread.sleep(4000);
		WebElement e4=driver.findElement(By.xpath("/html/body/form/input[1]"));
		e4.sendKeys("Prashant");
		
		Thread.sleep(4000);

		WebElement e7=driver.findElement(By.xpath("/html/body/form[2]/input"));
		e7.click();
		Thread.sleep(4000);
		WebElement e6=driver.findElement(By.xpath("/html/body/input[4]"));
		e6.click();
		Thread.sleep(4000);
		WebElement e8=driver.findElement(By.xpath("/html/body/input[6]"));
		e8.click();
		Thread.sleep(4000);
		//WebElement e9=driver.findElement(By.xpath("/html/body/a"));
		//e9.click();
		//Thread.sleep(4000);
		WebElement e10=driver.findElement(By.xpath("/html/body/select"));
		e10.click();
		Select s=new Select(e10);
		s.selectByIndex(1);
	
		
		Thread.sleep(4000);
		WebElement e11=driver.findElement(By.xpath("/html/body/input[7]"));
		e11.click();
		
		
		
	

		
		
		
		
	
	
	}

}
