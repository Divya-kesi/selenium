package day18_Screenshots;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class HeadlessTestingDemo {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");   //setting for headless mode of execution

		WebDriver driver = new ChromeDriver(options); // For chrome browser
//		WebDriver driver = new EdgeDriver(); //For edge browser
//		WebDriver driver = new FirefoxDriver(); //For firefox browser
//		ChromiumDriver driver = new ChromeDriver(); //for chrome browser

		// 2) open URL
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();

		// 3) validate title
		String act_title = driver.getTitle();
		System.out.println("Actual Title: " + act_title);

		if (act_title.equals("OrangeHRM")) {
			System.out.println("Test Passed");
		} else {
			System.out.println("Test Failed");
		}

		// 4) close browser
//		driver.close();
		driver.quit();

	}

}
