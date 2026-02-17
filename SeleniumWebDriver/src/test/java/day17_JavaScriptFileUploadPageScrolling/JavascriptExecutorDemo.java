package day17_JavaScriptFileUploadPageScrolling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorDemo {

	public static void main(String[] args) {
//		WebDriver driver = new ChromeDriver();
		ChromeDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//using sendKeys() 
//		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("John");
		
		//using Javascript Executor
		WebElement inputbox=driver.findElement(By.xpath("//input[@id='name']"));
		
		//passing the text into inputbox - alternate of sendKeys() method
//		JavascriptExecutor js = (JavascriptExecutor) driver;  //Type casting //So driver we are converting into JavaScript executor and then we are assigning into JavaScript executor variable.
		JavascriptExecutor js = driver;
		
		js.executeScript("arguments[0].setAttribute('value','John')", inputbox);
		
		//using click()
//		driver.findElement(By.xpath("//input[@id='male']")).click();
		
		//clicking on the element - alternate of click() method
		WebElement radiobtn=driver.findElement(By.xpath("//input[@id='male']"));
		js.executeScript("arguments[0].click()", radiobtn);
		

	}

}
