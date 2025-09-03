package practiceWorksheet;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationDemo {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		int rows=driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
		System.out.println("No of rows :"+rows);//5
		
		int colmns=driver.findElements(By.xpath("//table[@id='productTable']//th")).size();
		System.out.println("No of columns :"+colmns);//4
		
		//read all the data from rows & column
		for(int r=1;r<=rows;r++) {
			
			driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]//td[4]//input")).click();
			
			for(int c=1;c<=colmns;c++) {
			String value=driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]//td["+c+"]")).getText();
			//System.out.print(value +"\t");	
			}
			//System.out.println();
		}
		
		String pagetext=driver.findElement(By.xpath("//ul[@class='pagination']//a")).getText();
		
		int total_pages=Integer.parseInt(pagetext);
		
		for(int p=1;p<=4;p++) {
			
			for(int r=1;r<=rows;r++) {
				
				driver.findElement(By.xpath("//table[@id='productTable']//tr["+r+"]//td[4]//input")).click();
				
			
			if(p>1) {
				WebElement activepage=driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+p+"]"));
				
				activepage.click();
			}
			
		}
			
		}

	}}

