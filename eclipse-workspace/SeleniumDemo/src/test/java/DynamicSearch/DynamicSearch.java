package DynamicSearch;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicSearch {

	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("https://www.google.co.in/");
	driver.manage().window().maximize();
	
	driver.findElement(By.name("q")).sendKeys("java");
	
	Thread.sleep(3000);
	List <WebElement> list=driver.findElements(By.xpath("//ul[@role='listbox']//li//div[@role='option']"));
	System.out.println(list.size());
	
	for(int i=0;i<=list.size();i++) 
	{
		System.out.println(list.get(i).getText());
		if(list.get(i).getText().equals("java")) 
		{
			list.get(i).click();
			break;
			
		}
	}
	
	}

}
