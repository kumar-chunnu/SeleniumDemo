package navigation1tomany;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigation {

	public static void main(String[] args) {
		
		//WebDriver driver= new FirefoxDriver();
		WebDriver driver= new ChromeDriver(); 
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		Set<String> windowIDs= driver.getWindowHandles();
		
		
		 //1st approach
		/*
		List<String>windowList= new ArrayList(windowIDs);
		String parentId=windowList.get(0);
		String childId=windowList.get(1);

		driver.switchTo().window(childId);
		System.out.println("childID: "+driver.getTitle());
		
		driver.switchTo().window(parentId);
		System.out.println("parentID: "+driver.getTitle());
	*/
		
		//2nd approach
		
		for(String winId:windowIDs) 
		{
			String title=driver.switchTo().window(winId).getTitle();
			
			if(title.equals("https://www.orangehrm.com/")) 
			{
				System.out.println(driver.getCurrentUrl());
				
			}else
			{
				System.out.println(driver.getCurrentUrl());
				
			}
			
			
		}
		
	}

}
