package PageObjModel47;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage2 {
	
	WebDriver driver;

	// Constructor
	LoginPage2(WebDriver driver)
	{
	  this.driver = driver;
	  PageFactory.initElements(driver,this);//mandatory 
	}

	// Locators
	@FindBy(xpath="//input[@placeholder='Username']")WebElement txt_username;
	
	@FindBy(xpath="//input[@placeholder='Password']")WebElement txt_pwd;
	
	@FindBy(xpath="//button[normalize-space()='Login']")WebElement login;
	

	// Action methods
	public void setUserName(String user) {
		txt_username.sendKeys(user);
	}

	public void setpassword(String pwd) {
		txt_pwd.sendKeys(pwd);
	}

	public void login() {
		login.click();

	}

}
