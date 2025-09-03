package dependencyMethod44;

import org.testng.annotations.Test;

public class signupTest {

@Test(priority = 1,groups= {"regression"})	
void signupByFacebook(){
	System.out.println("singn up by facebook");
	
}

@Test(priority = 2,groups= {"regression"})
void singnupByTwitter() {
	System.out.println("sign up by twitter");
}


}
