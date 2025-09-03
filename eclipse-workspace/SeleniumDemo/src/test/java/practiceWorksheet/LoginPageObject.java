package practiceWorksheet;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPageObject {

	WebDriver driver;

	// constructor

	public LoginPageObject(WebDriver driver) {
		this.driver = driver;
	}

	// locator
	By txt_username_loc = By.xpath("//input[@placeholder='Username']");
	By txt_password_loc = By.xpath("//input[@placeholder='Password']");
	By login_btn = By.xpath("//button[normalize-space()='Login']");
	By company_branding = By.xpath("//img[@alt='company-branding']");
	By orange_hrm_logo = By.xpath("//div[@class='orangehrm-login-logo']//img[@alt='orangehrm-logo']");

	// Action

	public void SetUserName(String usr) {
		driver.findElement(txt_username_loc).sendKeys(usr);
	}

	public void SetPassword(String pwd) {
		driver.findElement(txt_password_loc).sendKeys(pwd);
	}

	public void SetLogin() {
		driver.findElement(login_btn).click();
	}
	
	public void display_comp_branding() {
		boolean comp_logo=driver.findElement(company_branding).isDisplayed();
		System.out.println("company logo status: "+comp_logo);
	}
	
	public void hrm_logo() {
		boolean hrm_logo=driver.findElement(orange_hrm_logo).isDisplayed();
		System.out.println("orange hrm logo status :"+hrm_logo);
	
	}

}
