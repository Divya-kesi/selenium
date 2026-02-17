package day10_AlertFames;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentAlert {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://mypage.rediff.com/login/dologin");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='txtlogin']")).sendKeys("xyz@gmail.com");
		driver.findElement(By.xpath("//input[@id='pass_box']")).sendKeys("admin");
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		
		Thread.sleep(5000);
		
		//switch to Alert
		Alert myalert=driver.switchTo().alert();
		myalert.accept();
		

	}

}
