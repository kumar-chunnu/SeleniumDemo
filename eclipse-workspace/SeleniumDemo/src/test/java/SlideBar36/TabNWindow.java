package SlideBar36;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabNWindow {

	public static void main(String[] args) {

	WebDriver driver=new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("https://www.orangehrm.com/");
	driver.manage().window().maximize();
	
	//selenium 4.x
//	driver.switchTo().newWindow(WindowType.TAB);//new tab
	driver.switchTo().newWindow(WindowType.WINDOW);
	
	driver.get("https://www.opencart.com/");
	
	
		
	}

}
