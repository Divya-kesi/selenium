package day16_KeyboardEventsAndSlider;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabsAndWindows {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.opencart.com/");
		
		//Selenium 4.x version onwards 
//		driver.switchTo().newWindow(WindowType.TAB);  //opens new tab and switch to it.
		driver.switchTo().newWindow(WindowType.WINDOW); //opens new browser window and switch to it.
		
		driver.get("https://orangehrm.com/");

	}

}
