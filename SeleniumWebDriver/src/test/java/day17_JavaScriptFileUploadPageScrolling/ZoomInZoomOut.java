package day17_JavaScriptFileUploadPageScrolling;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ZoomInZoomOut {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://demo.nopcommerce.com/"); // opens a smaller window
		Thread.sleep(3000);
//		driver.manage().window().minimize(); // minimize the page
//		Thread.sleep(3000);
		driver.manage().window().maximize(); // maximize the page
		Thread.sleep(3000);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("document.body.style.zoom='50%'"); // set zoom level 50%
		Thread.sleep(3000);
		js.executeScript("document.body.style.zoom='80%'"); //set zoom level 80%
		Thread.sleep(3000);
		

	}

}
