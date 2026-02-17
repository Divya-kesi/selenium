package day14_DatePickers;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DatePickerDemo {
	
	//selecting future date
	static void selectFutureDate(WebDriver driver,String year,String month,String date)   //user defined method
	{
		//select month and year
		while(true)
		{
			String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText(); //actual month
			String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();  //actual year
			if((currentMonth.equals(month)) && (currentYear.equals(year)))
			{
			  break;  //the brake command will completely exit from the while loop.
			}
			
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //next arrow
//			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); //previous arrow
			
		}
		//select date
		List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		
		for(WebElement dt : allDates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
		
	}
	
	//selecting past date
	static void selectPastDate(WebDriver driver,String year,String month,String date)   //user defined method
	{
		//select month and year
		while(true)
		{
			String currentMonth=driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText(); //actual month
			String currentYear=driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();  //actual year
			if((currentMonth.equals(month)) && (currentYear.equals(year)))
			{
			  break;  //the brake command will completely exit from the while loop.
			}
			
//			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click(); //next arrow
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click(); //previous arrow
			
		}
		//select date
		List<WebElement> allDates=driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//tbody//tr//td//a"));
		
		for(WebElement dt : allDates)
		{
			if(dt.getText().equals(date))
			{
				dt.click();
				break;
			}
		}
		
	}

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jqueryui.com/datepicker/");
		driver.manage().window().maximize();
		
		//switch to frame
		driver.switchTo().frame(0);
		
		//mtd-1: using sendKeys() - direct approach
//		driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("02/11/2025"); //mm/dd/yyyy format
		
		//mtd-2: using date picker
//		String year="2026"; //expected year
//		String month="May";  //expected month   //case sensitive
//		String date="20";    //expected date
		//Or you can pass this input through console window.
		
		driver.findElement(By.xpath("//input[@id='datepicker']")).click(); //opens date picker

		//1)
//		selectFutureDate(driver,"2025","May","24");
		
		//2)
//		String year="2025";
//		String month="May";
//		String date="24";
//		selectFutureDate(driver,year,month,date);
		
		selectPastDate(driver,"2023","April","24");
		
		

	}

}
