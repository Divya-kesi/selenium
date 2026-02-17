package PageObjectModelPattern;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;

//This is a Page Object Class by using PageFactory
public class LoginPage1 {

	WebDriver driver; // class variable

	// constructor
	LoginPage1(WebDriver driver) // local variable //will get from testcase
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);  //mandatory
	}

	// locators
	
//	@FindBy(xpath = "//input[@placeholder='Username']")
	
	@FindBy(how=How.XPATH, using="//input[@placeholder='Username']")
	WebElement txt_username; // locator and finding the element and store in a variable.
	
	
	@FindBy(xpath = "//input[@placeholder='Password']") // find the element
	WebElement txt_password; // store in variable
	@FindBy(xpath = "//button[normalize-space()='Login']") // find the element
	WebElement btn_login; // store in variable
	
	//Find all the links in the webpage
	@FindBy(tagName="a")   //find group of web elements 
	List<WebElement> links;  //store in a list

	// action methods
	public void setUsername(String user) 
	{
		txt_username.sendKeys(user);
	}
	
	public void setPassword(String pwd)
	{
		txt_password.sendKeys(pwd);
	}
	
	public void clickLogin()
	{
		btn_login.click();
	}

}
