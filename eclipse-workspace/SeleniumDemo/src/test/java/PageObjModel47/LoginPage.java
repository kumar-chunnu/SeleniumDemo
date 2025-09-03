package PageObjModel47;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	// constructor
	LoginPage(WebDriver driver)
	{
		this.driver = driver;
	}

	// locators
	By username_loc = By.xpath("//input[@placeholder='Username']");
	By pwd_loc = By.xpath("//input[@placeholder='Password']");
	By login_btn_loc = By.xpath("//button[normalize-space()='Login']");

	// action methods
	public void setUserName(String user) {
		driver.findElement(username_loc).sendKeys(user);
	}

	public void setpassword(String pwd) {
		driver.findElement(pwd_loc).sendKeys(pwd);
	}

	public void login() {
		driver.findElement(login_btn_loc).click();

	}

}
