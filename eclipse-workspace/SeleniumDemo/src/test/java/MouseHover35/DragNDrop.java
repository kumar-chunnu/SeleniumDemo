package MouseHover35;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragNDrop {

	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		driver.manage().window().maximize();
		
		Actions act= new Actions(driver);
		
		WebElement Seoul=driver.findElement(By.xpath("//div[@id='box5']"));
		WebElement SouthKorea=driver.findElement(By.xpath("//div[@id='box105']"));

		act.dragAndDrop(Seoul, SouthKorea).perform();
		
		WebElement oslo=driver.findElement(By.xpath("//div[@id='box1']"));
		WebElement norway=driver.findElement(By.xpath("//div[@id='box101']"));
		
		act.dragAndDrop(oslo, norway).perform();
		
	}
}
