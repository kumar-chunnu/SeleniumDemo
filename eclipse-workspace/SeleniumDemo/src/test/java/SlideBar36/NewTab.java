package SlideBar36;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.AcceptedW3CCapabilityKeys;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class NewTab {

	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("https://demo.nopcommerce.com/");
	driver.manage().window().maximize();
	
	WebElement reg=driver.findElement(By.xpath("//a[normalize-space()='Register']"));
	
	Actions act=new Actions(driver);
	
	//command +registration
	act.keyDown(Keys.COMMAND).click(reg).keyUp(Keys.COMMAND).perform();
	
	
	List<String>id=new ArrayList(driver.getWindowHandles());
	
	//switch to registration page
	driver.switchTo().window(id.get(1));
	driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("john");
	
	
	}

}
