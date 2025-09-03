package TestNgDemo42;

import org.testng.annotations.Test;

public class TestNgDemo {

	@Test(priority =1 )
	void open() 
	{
		System.out.println("opening");
	}
	
	@Test(priority = 2)
	void login()
	{
		System.out.println("login");
	}
	
	@Test(priority = 3)
	void logout() 
	{
		System.out.println("logout");
	}
	
	
}
