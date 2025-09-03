package practiceWorksheet;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CheckboxesDemo {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();

		List<WebElement> chkbox = driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));

		System.out.println("No of checkboxes :" + chkbox.size());
		

		// selecting all the chkboxes
		
//		for(int i=0;i<chkbox.size();i++) {
//			
//			chkbox.get(i).click();
//		}

		// Enhanced for loop
//		for(WebElement checkbox:chkbox) {
//			checkbox.click();
//		}
//		
		// select checkbox which I want

//		for (int i = 0; i < chkbox.size(); i++) {
//
//			if (i == 0 || i == 2 || i == 6) {
//				chkbox.get(i).click();
//			}
			// select weekname checkboxes as per my choices 

			String weekname = "Wednesday";
			switch (weekname) {
			case "Sunday":
				driver.findElement(By.xpath("//input[@id='sunday']")).click();
				break;
			case "Wednesday":
				driver.findElement(By.xpath("//input[@id='wednesday']")).click();
				break;
			 default:System.out.println("Invalid weekname!......");
			 
				

			}

		}

	}


