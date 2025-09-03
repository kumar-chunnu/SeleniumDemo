package paramdemo;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.AssertJUnit;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.AssertJUnit;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class ParamTesting 
{
	
	WebDriver driver;
	
	@BeforeClass
	@Parameters({"browser"})
	void setup(String br)
	{
		switch(br.toLowerCase())
		{
		case "chrome":driver=new ChromeDriver();break;
		case "firefox":driver=new FirefoxDriver();break;
		case "safari":driver=new SafariDriver();break;
		default:System.out.println("Invalid Browser!.......");return;
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://tutorialsninja.com/demo/index.php?route=common/home");
		driver.manage().window().maximize();
	}
	
	@Test (priority = 2)
	void testLogin()
	{
		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("mac");
	}
	
	
	@Test(priority = 1)
	void testLogo()
	{
		boolean logo=driver.findElement(By.xpath("//a[normalize-space()='Qafox.com']")).isDisplayed();
		AssertJUnit.assertEquals(logo, true);
	}
	
	@Test (priority = 3)
	void testTitle()
	{
		AssertJUnit.assertEquals(driver.getTitle(),"Your Store"); 
	}
	
	
	@AfterMethod
	@AfterClass 
	void tearDown() 
	{
		driver.close();
		
	}
	

}
