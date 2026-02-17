package day14_DatePickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


//*** Drop down for both Year, Month***
public class DatePickerDemo3 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='txtDate']")).click(); //opens date picker
		
		//input
		String requiredYear = "2021";
		String requiredMonth = "Jan";
		String requiredDate = "15";
		
		//select Year
		WebElement year=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select currentYear = new Select(year);
		currentYear.selectByVisibleText(requiredYear);
		
		//select Month
		WebElement month=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
		Select currentMonth = new Select(month);
		currentMonth.selectByVisibleText(requiredMonth);

		//select Date
		List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		for(WebElement date:allDates)
		{
			if(date.getText().equals(requiredDate))
			{
			    date.click();
			    break;
			}
		}
		

	}

}
