package day24_DependencyMethods;

import org.testng.annotations.Test;

//This class contains all login related test methods.
public class LoginTests {

	@Test(priority=1,groups= {"sanity"})
	void loginByEmail()
	{
		System.out.println("this is login by email..");
	}
	
	@Test(priority=2,groups= {"sanity"})
	void loginByFacebook()
	{
		System.out.println("this is login by Facebook..");
	}
	
	@Test(priority=3,groups= {"sanity"})
	void loginByTwitter()
	{
		System.out.println("this is login by Twitter..");
	}
}
