package day2_Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.demoblaze.com/index.html");
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
	    System.out.println(links.size()); //total number of links present in the web page. 
	    
	    List<WebElement> images = driver.findElements(By.tagName("img"));
		System.out.println(images.size()); //total number of images present in the web page.
		
		//linkText locator - preferable always
//		driver.findElement(By.linkText("Contact")).click();	
		//partialLinkText locator
		driver.findElement(By.partialLinkText("Con")).click();  //Tablets

	}

}
