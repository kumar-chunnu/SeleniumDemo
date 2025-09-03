package MouseHover35;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

public static void main(String[] args) throws InterruptedException {
	WebDriver driver= new ChromeDriver();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
	driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
	driver.manage().window().maximize();
	
	driver.switchTo().frame("iframeResult");

	WebElement box1=driver.findElement(By.xpath("//input[@id='field1']"));
	WebElement box2=driver.findElement(By.xpath("//input[@id='field2']"));
	WebElement button=driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
	
//one short copying xpath selector hub 3rd option
	//input[@id='field1']
	//input[@id='field2']
	//button[normalize-space()='Copy Text']
	
	box1.clear();//clear box 1
	box1.sendKeys("My new world");
	
	Actions action=new Actions(driver);
	
  //doubleclick action on button
	action.doubleClick(button).perform();
	
  //validatin box1 to box2
	@SuppressWarnings("deprecation")
	String txt=box2.getAttribute("value");
	System.out.println("captured value :"+txt);
	
	if(txt.equals("My new world"))
	{
		System.out.println("text copied");
	}
	else
	{
		System.out.println("Text not copied properly");
}}}
