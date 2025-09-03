package practiceWorksheet;


import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorDemo {

	public static void main(String[] args) {

		WebDriver driver= new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> winId=driver.getWindowHandles();
		
//		approach 1
		List<String>windowid=new ArrayList(winId);
		
		String parentid=windowid.get(0);
		String childid=windowid.get(1);
		
		String Titleparent=driver.switchTo().window(parentid).getTitle();
		
		System.out.println(Titleparent);
		
//		approach 2
		
//		for(String windowid:winId) {
//			String title=driver.switchTo().window(windowid).getTitle();
//			
//			System.out.println(title);
//			
//		if(title.equals("Human Resources Management Software | OrangeHRM HR Software")) {
//			
//		}
//		}
		
	 }

}
