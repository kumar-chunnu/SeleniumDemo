package Screenshort38;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShort {

	public static void main(String[] args) {

	WebDriver driver= new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("https://demo.nopcommerce.com/");
	driver.manage().window().maximize();
	
	//fullpage screenshot
	TakesScreenshot ts=(TakesScreenshot)driver;
	File sourcefile=ts.getScreenshotAs(OutputType.FILE);
	File targetfile=new File("/Users/rohitraj/eclipse-workspace/SeleniumDemo/snap.png");
	sourcefile.renameTo(targetfile);
	
	//capture the screenshot of specific section
	WebElement specificSnap=driver.findElement(By.xpath("//div[@class='category-grid home-page-category-grid']//div[@class='item-grid']"));
	File sourcefile1=specificSnap.getScreenshotAs(OutputType.FILE);
	File targetfile1=new File("/Users/rohitraj/eclipse-workspace/SeleniumDemo/snap1.png");
	sourcefile.renameTo(targetfile);
	
	//capture the screenshot of webelement
	WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
	File sourcefile2=logo.getScreenshotAs(OutputType.FILE);
	File targetfile2=new File("/Users/rohitraj/eclipse-workspace/SeleniumDemo/snap2.png");
	sourcefile.renameTo(targetfile);
	
	driver.quit();
	}

}
