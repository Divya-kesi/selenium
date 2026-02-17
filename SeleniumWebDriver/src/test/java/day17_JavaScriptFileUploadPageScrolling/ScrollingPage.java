package day17_JavaScriptFileUploadPageScrolling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollingPage {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
//		driver.get("https://demo.nopcommerce.com/");
//		driver.manage().window().maximize();
//		
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		
//		//***Vertical scroll bar (Y-axis scroll bar)***
//		//1) scroll down the page by pixel number
//		js.executeScript("window.scrollBy(0,1500)", "");
//		System.out.println(js.executeScript("return window.pageYOffset;"));  //return exact position where the scroll bar is stopped.
//
//		//2) scroll the page till the element is visible.
//		WebElement ele=driver.findElement(By.xpath("//strong[normalize-space()='Community poll']"));
//		js.executeScript("arguments[0].scrollIntoView();", ele);
//		System.out.println(js.executeScript("return window.pageYOffset;"));
//		
//		//3) scroll till end of the page
//		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
//		System.out.println(js.executeScript("return window.pageYOffset;"));
//		
//		Thread.sleep(5000);
//		
//		//4) scrolling up to initial position
//		js.executeScript("window.scrollBy(0,-document.body.scrollHeight)");
		
		//***Horizontal scroll bar (X-axis scroll bar)****
		driver.get("https://www.w3schools.com/howto/tryit.asp?filename=tryhow_css_menu_hor_scroll");
		driver.manage().window().maximize();
		driver.switchTo().frame("iframeResult");
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//1) scroll down the page by pixel number
		js.executeScript("window.scrollBy(500,0)");
		System.out.println(js.executeScript("return window.pageXOffset;"));
		
		Thread.sleep(3000);
		
		//2) scroll the page till the element is visible.
		WebElement ele=driver.findElement(By.xpath("//a[contains(text(),'Partners')]"));
		js.executeScript("arguments[0].scrollIntoView();", ele);
		System.out.println(js.executeScript("return window.pageXOffset;"));
		
		//3) scroll till end of the page
		js.executeScript("window.scrollBy(document.body.scrollWidth,0)");
		System.out.println(js.executeScript("return window.pageXOffset;"));
		
		Thread.sleep(5000);
		
		//4) scrolling up to initial position
		js.executeScript("window.scrollBy(-document.body.scrollWidth,0)");
		System.out.println(js.executeScript("return window.pageXOffset;"));
		
	}
}