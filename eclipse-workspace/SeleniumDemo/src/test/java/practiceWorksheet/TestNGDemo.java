package practiceWorksheet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestNGDemo {

	WebDriver driver;
	
	//open orangeHRM
	@Test(priority = 1)
	public void open()
	{
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
	}
	
	//login
	@Test(priority = 2)
	public void loginTest()
	{
		driver.findElement(By.xpath("//input[@placeholder='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
	}
	
	
	//logout
	@Test(priority = 3)
	public void logout()
	{
		driver.quit();
	}
	
	
	
	
}
