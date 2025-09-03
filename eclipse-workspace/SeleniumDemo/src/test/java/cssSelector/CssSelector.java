package cssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CssSelector {

	public static void main(String[] args) {

		WebDriver driver= new FirefoxDriver();
		
		//open url
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		// tag id
		driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("tshirt");
//		driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("t-shirt");
		
		//tag class
//		driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("tshirt");
//		driver.findElement(By.cssSelector(".search-box-text")).sendKeys("tshirt");
		
		//tag attribute
//		driver.findElement(By.cssSelector("input[name=q]")).sendKeys("tshirt");
//		if this type of 
//		driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("tshirt");
		
		
		//tag class attribute
		
//		driver.findElement(By.cssSelector("input.search-box-text[name=q]")).sendKeys("tshirt");
//		driver.findElement(By.cssSelector(".search-box-text[name=q]")).sendKeys("tshirt");
	
		driver.quit();
	}

}
