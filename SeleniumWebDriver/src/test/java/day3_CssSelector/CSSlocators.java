package day3_CssSelector;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CSSlocators {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.opencart.com/");
		driver.manage().window().maximize(); //maximize the browser window
		
		//CSS selectors
		
		//tag id  - tag#id 
//		System.out.println(driver.findElement(By.cssSelector("div#logo")).isDisplayed()) ;  //div=tagname, logo=id
		//#id - tagname : optional
//		System.out.println(driver.findElement(By.cssSelector("#logo")).isDisplayed());
		
		//tag class  tag.classname
//		driver.findElement(By.cssSelector("input.form-control")).sendKeys("MacBook");
		//.classname - tagname : optional
//		driver.findElement(By.cssSelector(".form-control")).sendKeys("MacBook");
		
		//tag attribute  tag[attribute="value"]
//		driver.findElement(By.cssSelector("input[placeholder=\"Search\"]")).sendKeys("MacBook");
		//tag attribute  tag[attribute='value']
//		driver.findElement(By.cssSelector("input[placeholder='Search']")).sendKeys("MacBook");
		//[attribute='value'] - tagname : optional
//		driver.findElement(By.cssSelector("[placeholder='Search']")).sendKeys("MacBook");
		
		//tag class attribute  
//		driver.findElement(By.cssSelector("input.form-control[name='search']")).sendKeys("MacBook");
		//tag - optional
		driver.findElement(By.cssSelector(".form-control[name='search']")).sendKeys("MacBook");
		
		
		
		

	}

}
