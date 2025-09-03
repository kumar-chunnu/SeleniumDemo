package practiceWorksheet;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHoverDemo {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://practice.expandtesting.com/hovers");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		WebElement user1=driver.findElement(By.xpath("//div[@class='container']//div[1]//img[1]"));
		WebElement viewProfile=driver.findElement(By.xpath("(//a[contains(text(),'View profile')])[1]"));
		
		Actions act=new Actions(driver);
		act.moveToElement(user1).moveToElement(viewProfile).click(). build().perform();
		
		
	}

}
