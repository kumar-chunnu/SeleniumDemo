package SlideBar36;

import java.awt.Point;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SlideBar {

	public static void main(String[] args) {
	WebDriver driver= new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
	driver.manage().window().maximize();
	
	Actions action=new Actions(driver);
	
	//min slider
	WebElement min_slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
	System.out.println("Default location of min slider :"+min_slider.getLocation());//(59, 289)
	
	action.dragAndDropBy(min_slider, 100, 0).perform();
	System.out.println("Location of min slider after movement :"+min_slider.getLocation());//(158, 257)
	
	//max slider
	WebElement max_slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
	System.out.println("Default location of max slider :"+max_slider.getLocation());//(581, 289)
	
	action.dragAndDropBy(max_slider, -100, 0).perform();
	System.out.println("Location of max slider after movement :"+max_slider.getLocation());//(481, 257)
	
		
	}
}
