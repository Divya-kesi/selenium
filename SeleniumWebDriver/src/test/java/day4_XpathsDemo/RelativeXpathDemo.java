package day4_XpathsDemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RelativeXpathDemo {

	public static void main(String[] args) {
		
		//Relative Xpath
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize();
		
		//Xpath with single attribute
//		driver.findElement(By.xpath("//input[@placeholder='Search']")).sendKeys("MacBook");
		
		//Xpath with multiple attributes
//		driver.findElement(By.xpath("//input[@name='search'][@placeholder='Search']")).sendKeys("MacBook");
		
		//Xpath with 'and'  'or' operators
//		driver.findElement(By.xpath("//input[@name='search' and @placeholder='Search']")).sendKeys("MacBook");
//		driver.findElement(By.xpath("//input[@name='search' or @placeholder='xyz']")).sendKeys("MacBook");  //placeholder='xyz' - incorrect
		
		//Xpath with text() method - using inner text 
//		driver.findElement(By.xpath("//a[text() = 'Desktops']")).click();  //perform click action as it is a link type of element."
		
//		boolean displaystatus = driver.findElement(By.xpath("//h3[text()='Featured']")).isDisplayed();
//		System.out.println(displaystatus);
		
//		String value=driver.findElement(By.xpath("//h3[text()='Featured']")).getText();
//		System.out.println(value);
		
		//Xpath with contains()
//		driver.findElement(By.xpath("//input[contains(@placeholder,'Sea')]")).sendKeys("MacBook");
		
		//Xpath with start-with()
//		driver.findElement(By.xpath("//input[starts-with(@placeholder,'Sea')]")).sendKeys("MacBook");
		
		//chained xpath
		boolean status = driver.findElement(By.xpath("//div[@id = 'logo']/a/img")).isDisplayed();
		System.out.println(status);
		
	}

}
