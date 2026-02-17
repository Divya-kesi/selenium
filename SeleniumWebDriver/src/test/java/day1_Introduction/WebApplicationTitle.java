package day1_Introduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//1) Launch browser (chrome)
//2) Open URL  https://demo.opencart.com/
//3) Validate title should be   "nopCommerce demo store"
//4) close page
public class WebApplicationTitle {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		String act_title=driver.getTitle();	
		if(act_title.equals("nopCommerce demo store"))
		{
			System.out.println("Test Passed");
		}
		else
		{
			System.out.println("Test Failed");
		}
		driver.close();
		

	}

}
