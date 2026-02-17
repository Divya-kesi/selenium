package PageObjectModelPattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

//This is a Login Page Object Class without using PageFactory
public class LoginPage {

	WebDriver driver; // class variable - "driver"

	// Constructor
	LoginPage(WebDriver driver) // local variable - "driver" //get this driver from test case
	{
		this.driver = driver;
	}

	// day2_Locators
	By txt_username_loc = By.xpath("//input[@placeholder='Username']");
	By txt_password_loc = By.xpath("//input[@placeholder='Password']");
	By btn_login_loc = By.xpath("//button[normalize-space()='Login']");


	// Action Methods
	public void setUsername(String user)   //this user will get from the actual test case 
	{
		driver.findElement(txt_username_loc).sendKeys(user);
	}
	
	public void setPassword(String pwd)  //this pwd will get from the actual test case
	{
		driver.findElement(txt_password_loc).sendKeys(pwd);
	}
	
	public void clickLogin()
	{
		driver.findElement(btn_login_loc).click();
	}

}
