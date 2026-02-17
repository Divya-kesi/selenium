package day8_NavigationMethods;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigationalCommands {

	public static void main(String[] args) throws MalformedURLException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();  // web driver instance
		//using get method
//		driver.get("https://demo.nopcommerce.com/");  //accepts URL only in the String format.
		
		//using navigate.to method
//		URL myurl = new URL("https://demo.nopcommerce.com/");
//		driver.navigate().to(myurl);                            //accepts URL in the URL object format.
		
		driver.navigate().to("https://demo.nopcommerce.com/"); //accepts URL in the String format.
//		Thread.sleep(2000);
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
//		Thread.sleep(2000);
		driver.navigate().back();
		System.out.println(driver.getCurrentUrl()); //https://demo.nopcommerce.com/
		
//		Thread.sleep(2000);
		driver.navigate().forward();
		System.out.println(driver.getCurrentUrl());  //https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
		
//		Thread.sleep(2000);
		driver.navigate().refresh();

	}

}
