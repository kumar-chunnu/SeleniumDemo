package Locator;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {

	public static void main(String[] args) {
	
	WebDriver driver= new ChromeDriver();
//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	driver.get("https://demo.nopcommerce.com/");
	driver.manage().window().maximize();
	
//	id
//	boolean dis=driver.findElement(By.id("flyout-cart")).isDisplayed();
//	System.out.println(dis);
	
//	name
//	driver.findElement(By.name("q")).sendKeys("mac");
	
//	partial nd linktext
//	driver.findElement(By.linkText("Register")).click();
//	driver.findElement(By.partialLinkText("Reg")).click();
	
//	tagName
//	List<WebElement>link =driver.findElements(By.tagName("a"));
//	System.out.println("Total no of tags :"+link.size());

//	class
	List<WebElement>images=driver.findElements(By.className("img"));
	System.out.println("Total no of images :"+images.size());

		
		
		
		
		
		
	}

}
