package day6_WebDriver_Methods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Conditional_Methods {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/register");
		driver.manage().window().maximize();
		
		//isDisplayed() 
		//method -1
//		WebElement logo = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
//		System.out.println("Display status of logo : " + logo.isDisplayed());   //true
		//method -2 
//		boolean status = driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']")).isDisplayed();
//		System.out.println("Display status : " + status); //true
		
		
		//isEnabled()
		//mtd-1
//		boolean status = driver.findElement(By.xpath("//input[@id='FirstName']")).isEnabled();
//		System.out.println("Enable status : "+ status);  //true
		//mtd-2
//		WebElement first_name=driver.findElement(By.xpath("//input[@id='FirstName']"));
//		System.out.println("Enable status : "+first_name.isEnabled());
		
		
		//isSelected()
		//ex-1 : radio button
//		WebElement male_rd=driver.findElement(By.xpath("//input[@id='gender-male']"));
//		WebElement female_rd=driver.findElement(By.xpath("//input[@id='gender-female']"));
//		
//		System.out.println("Before Selection .....................");
//		System.out.println(male_rd.isSelected());   //false
//		System.out.println(female_rd.isSelected());  //false
//		
//		System.out.println("After Selecting male .....................");
//		male_rd.click();  //select male radio button
//		System.out.println(male_rd.isSelected());   //true
//		System.out.println(female_rd.isSelected());  //false
//		
//		System.out.println("After Selecting female .....................");
//		female_rd.click();  //select female radio button
//		System.out.println(male_rd.isSelected());   //false
//		System.out.println(female_rd.isSelected());  //true
		
		//ex-2 : checkboxes
		Boolean newsletterstatus=driver.findElement(By.xpath("//input[@id='Newsletter']")).isSelected();
		System.out.println("Newsletter checkbox status : "+newsletterstatus); //true
		

	}

}
