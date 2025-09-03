package practiceWorksheet;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Day29_Practice {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();

//		driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("selenium");
//		driver.findElement(By.xpath("//input[@type='submit']")).click();
//		
//		List<WebElement> searchlinks=(List<WebElement>) driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results']//div/a"));
//		
//		System.out.println("Number of links:"+searchlinks.size());
//		
//		System.out.println("Printing and clicking on links......");
//		
//		for(WebElement links:searchlinks) {
//			System.out.println(links.getText());
//			links.click();
//		}
//		Set<String>winId=driver.getWindowHandles();
//		for(String windowID:winId)
//		{
//			String title=driver.switchTo().window(windowID).getTitle();
//			System.out.println(title);
//			
//		}
//		driver.quit();

		boolean gender_btn = driver.findElement(By.xpath("//input[@id='male']")).isSelected();

		System.out.println(gender_btn);
		System.out.println("after clicking on the button....");

		driver.findElement(By.xpath("//input[@id='male']")).click();
		boolean gender_btn1 = driver.findElement(By.xpath("//input[@id='male']")).isSelected();

		System.out.println(gender_btn1);

	}

}
