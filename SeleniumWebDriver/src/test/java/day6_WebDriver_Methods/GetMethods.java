package day6_WebDriver_Methods;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		//get(url) - opens the url on the browser
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(5000);
		
		//getTitle() - returns title of the page
//		System.out.println(driver.getTitle());  //OrangeHRM
		
		//getCurrentUrl() - returns URL of the current page
		System.out.println(driver.getCurrentUrl());
		
		//getPageSource()- returns source code of the page
//		System.out.println(driver.getPageSource()); // this will return entire page source in string format.
		
		//getWindowHandle() - returns ID of the single Browser window
//		String windowid = driver.getWindowHandle();    //return type: String
//		System.out.println("Window ID: " +windowid);
		
		//getWindowHandles() - returns ID's of the multiple browser windows
		driver.findElement(By.linkText("OrangeHRM, Inc")).click();  //this will open new browser window.
		Set<String> windowids = driver.getWindowHandles();   //return type : Set collection 
		System.out.println(windowids);
		

	}

}
