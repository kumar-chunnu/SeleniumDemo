package practiceWorksheet;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePicker {

	// selecting month & year
	static void selectMonthYr(WebDriver driver, String month, String year, String date) {
		while (true) {
			String curr_month = driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();// actual
																												// month
			String curr_year = driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();// actual
																												// yr
			if (curr_month.equals(month) && curr_year.equals(year)) {
				break;
			}
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();// next
			// driver.findElement(By.xpath("//span[@class='ui-icon
			// ui-icon-circle-triangle-w']")).click();//previous

		}
		// selecting date from datepicker
		List<WebElement> allDates = driver
				.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));

		for (WebElement dt : allDates) {

			if (dt.getText().equals(date)) {
				dt.click();
				break;
			}

		}

	}

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.manage().window().maximize();

		// switching to frame
		driver.switchTo().frame(0);

		String month = "August";
		String year = "2025";
		String date = "30";

		driver.findElement(By.xpath("//input[@id='datepicker']")).click();// open date picker

		selectMonthYr(driver, month, year, date);

	}

}
