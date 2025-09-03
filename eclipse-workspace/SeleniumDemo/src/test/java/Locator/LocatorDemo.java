package Locator;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorDemo {

	public static void main(String[] args) {
		
		//launch the browser
		 WebDriver driver= new ChromeDriver();
//		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 
		//get url
		driver.get("https://demo.nopcommerce.com/");
		//driver.get("https://www.amazon.in/");
		
		//maximize window
		driver.manage().window().maximize();
		
		//name
//		driver.findElement(By.name("q")).sendKeys("mac");
		
		//id  
//		boolean logoDisplayStatus=driver.findElement(By.id("small-searchterms")).isDisplayed();
//		System.out.println(logoDisplayStatus);
		
		//linktext & partialLinkText
//		driver.findElement(By.linkText("Register")).click();
//		driver.findElement(By.partialLinkText("Reg")).click();
		
		//tagName
//		List<WebElement>links=driver.findElements(By.tagName("a"));
//		System.out.println("Total no of links :"+links.size());
		
//		List<WebElement>images=driver.findElements(By.tagName("img"));
//		System.out.println("Total no of images :"+images.size());
	
		
		//classname headerlink
//		List<WebElement>headerLogo=driver.findElements(By.className("header-logo"));
//		System.out.println("total no of headerLogo :"+headerLogo.size());

	}}
		
		
		