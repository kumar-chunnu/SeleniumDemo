package TitleTesting;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TitleTest {

	public static void main(String[] args) {

//		launching browser
		WebDriver driver= new ChromeDriver();
	
//		opening url
		driver.get("https://demo.nopcommerce.com/");
		
//		validating title
		String str=driver.getTitle();
		
		if(str.equals("nopCommerce demo store. Home page title"))
		{
			System.out.println("test passed");
			
		}
		else {
			System.out.println("test failed");
		}
		driver.quit();

	}

}
