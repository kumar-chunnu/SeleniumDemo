package practiceWorksheet;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestLogin {

	WebDriver driver;

	@BeforeClass
	void setUp() {
		driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.manage().window().maximize();
	}

	@Test
	void testLogin() {
		LoginPageObject lp= new LoginPageObject(driver);
		lp.display_comp_branding();
		lp.hrm_logo();
		
		lp.SetUserName("Admin");
		lp.SetPassword("admin123");
		lp.SetLogin();
	}

	@AfterClass
	void tearDown() {
		driver.quit();
	}

}
