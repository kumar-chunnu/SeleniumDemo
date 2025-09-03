package practiceWorksheet;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
//		simple alert
//		driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
		
//		confirmation alert
//		driver.findElement(By.xpath("//button[@id='confirmBtn']")).click();
		
//		pop up alert
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		
		
		Thread.sleep(3000);
		Alert myalert=driver.switchTo().alert();
		
		System.out.println(myalert.getText());
		myalert.sendKeys("Rohit");
		
		myalert.accept();
		
		String text=driver.findElement(By.xpath("//p[@id='demo']")).getText();
		if(text.contains("Rohit")) {
			System.out.println("test passed!...");
		}
		else {
			System.out.println("test failed!.....");
		}
	}

}
