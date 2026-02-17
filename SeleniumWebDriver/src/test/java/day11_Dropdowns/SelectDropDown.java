package day11_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		WebElement drpCountryEle=driver.findElement(By.xpath("//select[@id='country']"));
		
		Select drpCountry = new Select(drpCountryEle); 
		
		//select option from the dropdown.
//		drpCountry.selectByVisibleText("France");  //this will select the value from the dropdown.
//		drpCountry.selectByValue("japan");
//		drpCountry.selectByIndex(2);
		
		//capture all the options from the dropdown.
		List<WebElement> options=drpCountry.getOptions();
		System.out.println("Total number of options in a drop down"+ options.size());   //10
		
		//printing all the options in console window
		
		//using normal for loop
//		for(int i=0; i<options.size(); i++)
//		{
//			System.out.println(options.get(i).getText());
//		}
		
		//using enhanced for loop
		for(WebElement op:options)
		{
			System.out.println(op.getText());
		}
		
		
		
		

	}

}
