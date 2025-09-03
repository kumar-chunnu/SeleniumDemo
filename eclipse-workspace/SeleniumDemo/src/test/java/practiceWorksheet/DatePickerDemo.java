package practiceWorksheet;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DatePickerDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();
		
		String month = "Aug";
		String year = "2015";
		String date = "30";
		
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();
		
		WebElement mnth_drpdwn=driver.findElement(By.xpath("//select[@aria-label='Select month']"));
		
		Select mnth_drp=new Select(mnth_drpdwn);
		mnth_drp.selectByVisibleText(month);
		
		WebElement yr_drpdwn=driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select yr_drp=new Select(yr_drpdwn);
		yr_drp.selectByVisibleText(year);
		
		
		


		
		
	}

}
