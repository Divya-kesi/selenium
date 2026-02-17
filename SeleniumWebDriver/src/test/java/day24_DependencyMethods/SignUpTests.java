package day24_DependencyMethods;

import org.testng.annotations.Test;

//this class contains all signup related test methods
public class SignUpTests {

	@Test(priority=1,groups= {"regression"})
	void signUpByEmail()
	{
		System.out.println("this is sign up by email..");
	}
	
	@Test(priority=2,groups= {"regression"})
	void signUpByFacebook()
	{
		System.out.println("this is sign up by facebook..");
	}
	
	@Test(priority=3,groups= {"regression"})
	void signUpByTwitter()
	{
		System.out.println("this is sign up by twitter...");
	}
}
