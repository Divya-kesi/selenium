package day22_TestNGDemo;

import org.testng.annotations.Test;

//creating test case in TestNG style
//no main method in class

//1) open application
//2) login application
//3) logoff application
public class FirstTestCase {
	@Test(priority=200)
	void logout()  //this method is for logout from application
	{
		System.out.println("logout from application..");
	}
	@Test(priority=10)
	void openapp()   //this method is for opening the application
	{
		System.out.println("opening application...");
	}
	@Test(priority=50)
	void login()  //this method is for login into application
	{
		System.out.println("login to the application");
	}


}
