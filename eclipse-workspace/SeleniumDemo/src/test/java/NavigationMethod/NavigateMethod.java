package NavigationMethod;

import java.net.MalformedURLException;

import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class NavigateMethod {

	public static void main(String[] args) throws MalformedURLException {

		WebDriver driver = new FirefoxDriver();
		driver.manage().window().maximize();

		// URL myurl= new URL("https://demo.nopcommerce.com/");
		// driver.navigate().to(myurl);

		// driver.get() & driver.navigate().to() works same
		// But navigate().to() accept string as well as URL object bt driver.get method
		// accept only string format.

		// driver.get("https://demo.nopcommerce.com/");--accept only url in the string
		// format
		driver.navigate().to("https://demo.nopcommerce.com/");
		driver.navigate().to("https://demo.opencart.com/");

		// navigate().back()
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl());

		// navigate().forward()
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());

		// navigate().refresh()
		driver.navigate().refresh();
		System.out.println(driver.getCurrentUrl());

	}

}
