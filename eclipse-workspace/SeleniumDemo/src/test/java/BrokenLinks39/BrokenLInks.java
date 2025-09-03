package BrokenLinks39;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLInks {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();

		//capture all the links from website 
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println(links.size());

		int noOfBrokenLinks=0;
		for (WebElement linkElement : links)
		{
			@SuppressWarnings("deprecation")
			String hrefattvalue = linkElement.getAttribute("href");
			
			if (hrefattvalue == null || hrefattvalue.isEmpty())
			{
				System.out.println("href value is null or empty so not possible to check!");
				continue;
			}

			// hit url
			try {
				URL linkurl = new URL(hrefattvalue);// converted href value from stiring to URL format
				HttpURLConnection conn = (HttpURLConnection) linkurl.openConnection();// open connection to the server
				conn.connect();// connect to server & send request to server

				if (conn.getResponseCode() >= 400) {
					System.out.println(hrefattvalue + "========>broken links");
					noOfBrokenLinks++;

				} else {
					System.out.println(hrefattvalue + "========>Not a broken links");
				}

			} catch (Exception e) {
			}

		}
		System.out.println("no of broken links :" + noOfBrokenLinks);

	}

}
