package day14_DatePickers;

import java.time.Duration;
import java.time.Month;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

 // ***** DROP DOWN for YEAR , NO Drop down for MONTH *****
//Note: ** This code is correct but for different type of date picker.
public class DatePickerDemo2 {

	//user defined method for converting month from String ---> Month Object
	static Month convertMonth(String month)	
	{
		HashMap<String, Month> monthMap = new HashMap<String, Month>();
		monthMap.put("Jan", Month.JANUARY);
		monthMap.put("Feb", Month.FEBRUARY);
		monthMap.put("Mar", Month.MARCH);
		monthMap.put("Apr", Month.APRIL);
		monthMap.put("May", Month.MAY);
		monthMap.put("Jun", Month.JUNE);
		monthMap.put("Jul", Month.JULY);
		monthMap.put("Aug", Month.AUGUST);
		monthMap.put("Sep", Month.SEPTEMBER);
		monthMap.put("Oct", Month.OCTOBER);
		monthMap.put("Nov", Month.NOVEMBER);
		monthMap.put("Dec", Month.DECEMBER);
		
		Month vmonth = monthMap.get(month);
		
		if(vmonth == null)
		{
			System.out.println("Invalid Month ....."+month);
		}
		
		return vmonth;
	}
	
	static void selectDate(WebDriver driver, String requiredYear, String requiredMonth, String requiredDate)
	{
		//select Year
		WebElement yearDropDown=driver.findElement(By.xpath("//select[@class='ui-datepicker-year']"));
		Select selectYear = new Select(yearDropDown);
		selectYear.selectByVisibleText(requiredYear);
		
		//select Month
		while(true)
		{
		String displayMonth=driver.findElement(By.xpath("//select[@class='ui-datepicker-month']")).getText();	//displayed month
		
		//mtg-2 (for display month)
//			WebElement monthDropDown = driver.findElement(By.xpath("//select[@class='ui-datepicker-month']"));
//			Select selectMonth = new Select(monthDropDown);
//			String displayMonth = selectMonth.getFirstSelectedOption().getText();  //getFirstSelectedOption().getText();: Gets the text of the currently selected option.

		
		//convert requiredMonth, displayMonth from String to Month Object
		Month expectedMonth=convertMonth(requiredMonth);
		Month currentMonth=convertMonth(displayMonth);
		
		//compare months 
		int result=expectedMonth.compareTo(currentMonth); //compareTo() is a method in Month class  //This command will return either less than zero ,greater than zero or equal to zero.
		// 0 --> months equal
		// >0 --> future month
		// <0 ---> past month
		
		if(result<0)
		{
			//past month
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		}
		else if(result>0)
		{
			//future month
			driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']")).click();
		}
		else
		{
			break;  //if result=0
		}
		
		}
		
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
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//input
		String requiredYear = "2021";
		String requiredMonth = "Apr";
		String requiredDate = "15";
		
		driver.findElement(By.xpath("//input[@id='txtDate']")).click();  //opens date picker
		
		selectDate(driver,requiredYear,requiredMonth,requiredDate);
		

	}

}
