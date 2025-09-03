package JavaScriptExecutor37;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();

		ChromeDriver js = driver;

		// scroll down page by pixel no
//		js.executeScript("window.scrollBy(0,1200)", "");
//		System.out.println(js.executeScript("return window.pageYOffset;"));

		// scroll till element is visible
//		WebElement labelChecking = driver.findElement(By.xpath("//strong[normalize-space()='Featured products']"));
//		js.executeScript("arguments[0].scrollIntoView();", labelChecking);
//		System.out.println(js.executeScript("return window.pageYOffset;"));

		// scroll page till end
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));

		Thread.sleep(3000);

		// scrolling upto initial postion
		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		System.out.println(js.executeScript("return window.pageYOffset;"));

	}
}
