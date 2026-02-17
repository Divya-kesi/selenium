package day11_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BootstrapDropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://jquery-az.com/boots/demo.php?ex=63.0_2");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//button[contains(@class,'multiselect')]")).click(); //opens dropdown options
		
		//select single option from dropdown
		//XPath for that particular option for that particular checkbox and perform the click action.
		driver.findElement(By.xpath("//input[@value='Java']")).click();
		
		//capture all the options and then find out size.
		List<WebElement> options=driver.findElements(By.xpath("//ul[contains(@class,'multiselect')]//label"));
		System.out.println("Number of options : " + options.size());
		
		//printing options from dropdown.
		//enhanced for loop
//		for(WebElement op:options)
//		{
//			System.out.println(op.getText());
//		}
		//normal for loop
//		for(int i=0; i<options.size();i++)
//		{
//			System.out.println(options.get(i).getText());
//		}
		
		//select multiple options
		for(WebElement op:options)
		{
			String opt=op.getText();
			if(opt.equals("Angular") || opt.equals("Python") || opt.equals("MySQL"))
			{
				op.click();
			}
		}
		
		
		
		
		
		
	}
	
}