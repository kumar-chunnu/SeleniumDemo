package practiceWorksheet;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinkDemo {

	public static void main(String[] args) {

		WebDriver driver=new ChromeDriver();
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List<WebElement>links=driver.findElements(By.tagName("a"));
		System.out.println("Total no of links on this page :"+links.size());
		
		int noOfBrokenLinks=0;
		
		for(WebElement linkElement:links) {
			
			String hrefValue=linkElement.getAttribute("href");
			
			if(hrefValue==null ||hrefValue.isEmpty()) {
				System.out.println("If href value is null and empty so not possible to check!....");
				continue;
			}
			//hit url to the server
			try
			{
				URL LinkURL=new URL(hrefValue);//converted href value from string to URL format
				
				HttpURLConnection conn=(HttpURLConnection) LinkURL.openConnection();
				conn.connect();
				
				if(conn.getResponseCode()>=400) {
					System.out.println(hrefValue+"======>Broken links");
					noOfBrokenLinks++;
					
				}else {
					System.out.println(hrefValue+"======>Not a broken links");
				}
				
			}
			catch(Exception e) {
				
			}
		}System.out.println("No of broken links :"+noOfBrokenLinks);
		
		
		
		
		
	}

}
