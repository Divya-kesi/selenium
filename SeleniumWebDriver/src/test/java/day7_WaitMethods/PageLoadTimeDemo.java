package day7_WaitMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PageLoadTimeDemo {

	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); // Web driver instance
		
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("John");

	}

}
