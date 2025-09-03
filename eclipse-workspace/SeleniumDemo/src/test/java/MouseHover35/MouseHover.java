package MouseHover35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
public class MouseHover {

	public static void main(String[] args) {

	WebDriver driver= new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("https://www.tirumala.org/");
	driver.manage().window().maximize();
	
	WebElement temple=driver.findElement(By.xpath("//a[normalize-space()='Temples']"));
	WebElement legend =driver.findElement(By.xpath("//a[@href='TempleLegend.aspx']"));
	
	Actions action= new Actions(driver);
	
  //mouse hover
	action.moveToElement(temple).moveToElement(legend).click().build().perform();
//	action.moveToElement(temple).moveToElement(legend).click().perform();
	}
}
