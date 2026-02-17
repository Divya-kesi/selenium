package day2_Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		
		// name - Locator
		// locate an element using name attribute.
//		WebElement searchbox = driver.findElement(By.name("search"));
		//performed action on the Web element
//		searchbox.sendKeys("MacBook");
		
		//2
//		driver.findElement(By.name("search")).sendKeys("Macbook");
		
		//id - Locator
		//1
//		WebElement logo = driver.findElement(By.id("logo"));
//		Boolean status = logo.isDisplayed();
//		System.out.println("Display status : "+status);
		
		//2
//		Boolean status=driver.findElement(By.id("logo")).isDisplayed();
//		System.out.println("Display status : "+status);
		
		//3
//		System.out.println(driver.findElement(By.id("logo")).isDisplayed());
		
		
		//linkText & partialLinkText
		//linkText locator - preferable always
//		driver.findElement(By.linkText("Tablets")).click();	
//		driver.findElement(By.linkText("Contact Us")).click();
		
		//partialLinkText
//		driver.findElement(By.partialLinkText("Tab")).click();  //Tablets
//		driver.findElement(By.partialLinkText("lets")).click();   //Tablets
		
		//classname
//		List<WebElement> headerLinks = driver.findElements(By.className("list-inline-item"));
//		System.out.println(headerLinks.size());	//number of header links in web page.
		
		//tagname
//	    List<WebElement> links=driver.findElements(By.tagName("a"));
//	    System.out.println(links.size()); //total number of links present in the web page. 
		
//		List<WebElement> images = driver.findElements(By.tagName("img"));
//		System.out.println(images.size()); //total number of images present in the web page. 
		
		
		//findElement() Vs findElements()
//		WebElement ele=driver.findElement(By.id("xyz")); //incorrect locator //NoSuchElementException
		
//		List<WebElement> ele=driver.findElements(By.id("xyz")); //incorrect locator 
//		System.out.println(ele.size());
		
		
		
		
		
		

	}

}
