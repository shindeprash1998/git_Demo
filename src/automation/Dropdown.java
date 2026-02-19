package automation;
//Assignment 124
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown 
{
    public static void main(String[] args) 
    {
        ChromeDriver driver = new ChromeDriver();

        driver.get("https://grotechminds.com/registration/");
        driver.manage().window().maximize();

        // Locate the dropdown using select tag
        WebElement skillDropdown = driver.findElement(By.id("Skills"));

        // Create Select object
        Select s1 = new Select(skillDropdown);

        // Select option by visible text
        s1.selectByVisibleText("Non-Technical Skills");
    }
}
