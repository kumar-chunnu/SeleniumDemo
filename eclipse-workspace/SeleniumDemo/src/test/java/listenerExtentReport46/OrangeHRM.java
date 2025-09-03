package listenerExtentReport46;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

//@Listeners(listenerExtentReport46.MyListener.class)
public class OrangeHRM {
	
	WebDriver driver;
	
	@BeforeClass
	void setup() {
		driver= new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
	}
	@Test(priority = 1)
	void testLogo() {
		boolean logo=driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
		AssertJUnit.assertEquals(logo, true);
	}
	
	@Test(priority = 2)
	void testTitle() {
		String title=driver.getTitle();
		AssertJUnit.assertEquals(title, "hrm");
	}
	
	@Test(priority = 3,dependsOnMethods = {"testTitle"} )
	void testURL() {
		driver.get(null);
		
	}
	
	
	@AfterClass
	void tearDown() {
		driver.close();
	}
	

}
