package dependencyMethod44;

import org.testng.annotations.Test;

public class payementTest {
	
	@Test(priority = 1,groups= {"sanity","regression","functional"})
	void paymentByFacebook() {
		System.out.println("payment through facebook");
	}
	
	@Test(priority = 2,groups= {"sanity","regression","functional"})
	void paymentByTwitter() {
		System.out.println("payment through twitter");
	}

}
