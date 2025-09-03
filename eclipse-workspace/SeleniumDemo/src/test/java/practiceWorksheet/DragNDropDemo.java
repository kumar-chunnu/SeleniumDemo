package practiceWorksheet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragNDropDemo {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Static.html");
		driver.manage().window().maximize();
		
		
		WebElement src_angular=driver.findElement(By.xpath("//img[@id='angular']"));
		WebElement destn_drp_area=driver.findElement(By.xpath("//div[@id='droparea']"));

		Actions act=new Actions(driver);
		act.dragAndDrop(src_angular, destn_drp_area).perform();
		
		
		
		
		
		
	}

}
