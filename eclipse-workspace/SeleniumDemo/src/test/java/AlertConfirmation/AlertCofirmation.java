package AlertConfirmation;
//29 video confirmation,pop up,simple,without switch command we can use explicit wait
//(explicit wait variable).untill(expectedCondition.alertIsPresent();
//authenticated popup use http://username:pwd@...url
//https://admin:admin@the-internet.herokuapp.com/basic_auth

import java.time.Duration;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertCofirmation {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver= new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://testautomationpractice.blogspot.com/");
//		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");
		driver.manage().window().maximize();
		
	//simple alert
		
	driver.findElement(By.xpath("//button[@id='alertBtn']")).click();
	
	Alert alert=driver.switchTo().alert();
	System.out.println(alert.getText());
	Thread.sleep(3000);
	alert.accept();
	

		
	
	}

}
