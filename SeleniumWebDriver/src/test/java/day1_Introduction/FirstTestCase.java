package day1_Introduction;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.WebDriver;

//Test Case 1
//1) Launch browser (chrome)
//2) Open URL : https://demo.opencart.com/
//3) Validate title should be "Your Store"
//4) Close browser

public class FirstTestCase {

	public static void main(String[] args) {
		//1) Launch browser (chrome)
		//ChromeDriver driver = new ChromeDriver();
//		WebDriver driver = new ChromeDriver();
		//Launch Edge browser
		WebDriver driver = new EdgeDriver();
		//Launch Firefox browser
//		WebDriver driver = new FirefoxDriver();
		
		//2) Open URL : https://demo.opencart.com/
		driver.get("https://demo.opencart.com/");
		
		//3) Validate title should be "Your Store"
		String act_title=driver.getTitle();
		if(act_title.equals("Your Store"))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		
		//4) Close browser
		//driver.close();
		driver.quit();		
		
		
		

	}

}
