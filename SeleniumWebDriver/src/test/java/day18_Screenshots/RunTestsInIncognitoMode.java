package day18_Screenshots;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chrome.ChromeOptions;

public class RunTestsInIncognitoMode {

	public static void main(String[] args) {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		
		WebDriver driver = new ChromeDriver(options);
		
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
//		driver.quit();
		

	}

}
