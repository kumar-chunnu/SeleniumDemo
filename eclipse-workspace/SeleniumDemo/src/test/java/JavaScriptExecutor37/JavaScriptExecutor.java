package JavaScriptExecutor37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavaScriptExecutor {

	public static void main(String[] args) {

//	WebDriver driver=new ChromeDriver();
		ChromeDriver driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

		WebElement name = driver.findElement(By.xpath("//input[@id='name']"));

//	JavaScriptExecutor js=(JavaScriptExecutor)driver;
//	ChromeDriver js= driver;

		// alternative of sendkeys use when elementInterceptedException
		driver.executeScript("arguments[0].setAttribute('value','john')", name);

		// clicking on element---alternate of click
		WebElement rbutton = driver.findElement(By.xpath("//input[@id='male']"));
		driver.executeScript("arguments[0].click()", rbutton);

	}

}
