package day9_CheckboxesRadioButtons;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioCheckboxAssign {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Radio Buttons
		driver.get("https://practice.expandtesting.com/radio-buttons");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='yellow']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='black']")).click();
		
		
		//Checkboxes
//		driver.get("https://practice.expandtesting.com/checkboxes");
//		driver.manage().window().maximize();
//		
//		WebElement chk1=driver.findElement(By.xpath("//input[@id='checkbox1']"));
//		if(!chk1.isSelected())  //not already selected (!)
//		{
//			chk1.click();
//		}
//		Thread.sleep(5000);
//		WebElement chk2=driver.findElement(By.xpath("//input[@id='checkbox2']"));
//		if(!chk2.isSelected())  //not already selected
//		{
//			chk2.click();
//		}

	}

}
