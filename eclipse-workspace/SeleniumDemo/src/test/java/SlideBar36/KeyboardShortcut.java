package SlideBar36;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardShortcut {

	public static void main(String[] args) {

	WebDriver driver=new ChromeDriver();
	
	driver.get("https://text-compare.com/");
	driver.manage().window().maximize();
	
	driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("welcome");
	
	Actions act=new Actions(driver);
	
	//ctrl+A
	act.keyDown(Keys.COMMAND).sendKeys("A").keyUp(Keys.COMMAND).perform();
	
	//ctrl+c
	act.keyDown(Keys.COMMAND).sendKeys("C").keyUp(Keys.COMMAND).perform();
	
	//tab
	act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
	
	
	//ctrl+v
	act.keyDown(Keys.COMMAND).sendKeys("V").keyUp(Keys.COMMAND).perform();
		
		
	}
}
