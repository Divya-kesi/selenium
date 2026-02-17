package day10_AlertFames;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleAlerts {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//1) normal alert with ok button
//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Alert']")).click();  //opens alert box
//		Thread.sleep(5000);
//		
////		Alert myalert=driver.switchTo().alert(); // switch to alert window.
////		myalert.accept();
//		
//		driver.switchTo().alert().accept();
		
		//2) Confirmation Alert - OK & Cancel
//		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Confirm']")).click();  //opens alert box
//		Thread.sleep(5000);
//		
////		driver.switchTo().alert().accept(); //close alert window using ok button.
//		driver.switchTo().alert().dismiss();  //close alert window using cancel button.
		
		
		//3) Prompt Alert - Input box
		driver.findElement(By.xpath("//button[normalize-space()='Click for JS Prompt']")).click();  //opens alert box
		Thread.sleep(5000);
		
		Alert myalert = driver.switchTo().alert();  //switch to alert window
		System.out.println("Text msg on alert: "+myalert.getText());  //I am a JS prompt
		myalert.sendKeys("Welcome");
		Thread.sleep(5000);
		myalert.accept();
		
		String res=driver.findElement(By.xpath("//p[@id='result']")).getText();
		
		if(res.contains("Welcome"))
		{
			System.out.println("test passed");
		}
		else
		{
			System.out.println("test failed");
		}
		
		
		
		
		
		
		
		
		

	}

}
