package day11_Dropdowns;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class AssignmentDropDown {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Assign -1:
//		driver.get("https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
//		driver.manage().window().maximize();
//		
//		WebElement country=driver.findElement(By.xpath("//select[@id='country-list']"));
//		Select countrydp = new Select(country);
//		
////		countrydp.selectByVisibleText("Brazil");  //Brazil
////		countrydp.selectByValue("2");  //China
////		countrydp.selectByIndex(0);   //Select country
//		
//		List<WebElement> options = countrydp.getOptions();
//		System.out.println(options.size());
//		
//		for(WebElement opt:options)
//		{
//			System.out.println(opt.getText());
//		}
		
		//Assign - 3:
//		driver.get("https://testautomationpractice.blogspot.com/");
//		driver.manage().window().maximize();
		
//		WebElement colors=driver.findElement(By.xpath("//select[@id='colors']"));
//		Select colorsdp = new Select(colors);
		
		//select single option
//		colorsdp.selectByVisibleText("Red");

		//multi select options
//		List<WebElement> options=colorsdp.getOptions();
//		for(WebElement opt:options)
//		{
//			
//			String op=opt.getText();
//			if(op.equals("White") || op.equals("Green"))
//			{
//				opt.click();
//			}
//		}
		
//		for(WebElement op:options)
//		{
//			System.out.println(op.getText());
//		}
		
		
		//Assign -2:
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--span oxd-main-menu-item--name'][normalize-space()='PIM']")).click();
		driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[3]/div[1]/div[2]/div[1]/div[1]/div[1]")).click();
		
		//select single option
		driver.findElement(By.xpath("//span[normalize-space()='Freelance']")).click();
		
		//count number of options
//		List<WebElement> options = driver.findElements(By.xpath("//div[@role='listbox']//span"));
//		System.out.println(options.size());
//		for(WebElement opt:options)
//		{
//			System.out.println(opt.getText());
//		}
		
		
		
		
		

	}

}
