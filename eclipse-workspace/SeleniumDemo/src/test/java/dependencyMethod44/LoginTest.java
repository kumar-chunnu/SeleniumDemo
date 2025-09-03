package dependencyMethod44;

import org.testng.annotations.Test;

public class LoginTest {

	
@Test(priority = 1,groups= {"sanity"})	
void loginByFacebook()
{
	System.out.println("login by facebook");
	
}
@Test(priority = 2,groups= {"sanity"})
void loginByInsta() {
	System.out.println("login by insta");
}

@Test(priority = 3,groups= {"sanity"})
void loginByTwitter() {
	System.out.println("login by twitter");
}
	
	
	

}
