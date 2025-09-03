package practiceWorksheet;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticWebTableDemo {

	public static void main(String[] args) {

		WebDriver driver =new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//1
			driver.get("https://blazedemo.com/");
			driver.manage().window().maximize();
		//2	
			driver.findElement(By.xpath("//select[@name='fromPort']")).sendKeys("Boston");
		//3	
			driver.findElement(By.xpath("//select[@name='toPort']")).sendKeys("London");
		//4	
			driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		//5
			int rows=driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();
			System.out.println("number of rows in table:"+rows); //5
		
		//6 - capture prices then store in array
			
			String pricesArr[]=new String[rows];   //0-4
			
			for(int r=1;r<=rows;r++)
			{
				String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[6]")).getText();
				pricesArr[r-1]=price; //adding price into array
			}
			//7- Sort prices then find lower price value
			
			for(String arrvalue:pricesArr)
			{
				System.out.println(arrvalue);
			}
			
			Arrays.sort(pricesArr); // this will able to sort strings. so no need to convert to number
			String lowestPrice=pricesArr[0];
			System.out.println("Lower price:"+lowestPrice);
		
			//8- Find record in table having lower price
			
			for(int r=1;r<=rows;r++)
			{
				String price=driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[6]")).getText();
				
				if(price.equals(lowestPrice))
				{
					driver.findElement(By.xpath("//table[@class='table']//tbody//tr["+r+"]/td[1]//input")).click();
					break;
				}

			}
			
		
	}

}
