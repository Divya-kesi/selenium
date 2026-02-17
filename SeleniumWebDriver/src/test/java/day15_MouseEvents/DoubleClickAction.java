package day15_MouseEvents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClickAction {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml5_ev_ondblclick3");
		driver.manage().window().maximize();
		
		//switch to frame
//		WebElement frame=driver.findElement(By.xpath("//iframe[@id='iframeResult']"));
//		driver.switchTo().frame(frame);  // switch to frame by using WebElement
		
		driver.switchTo().frame("iframeResult");   //switch to frame by frameid
		
		WebElement box1 = driver.findElement(By.xpath("//input[@id='field1']"));
		WebElement box2 = driver.findElement(By.xpath("//input[@id='field2']"));
		WebElement button = driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		box1.clear(); //clears the text in Field1
		box1.sendKeys("Welcome");
		
		//Double click action on the button
		Actions act = new Actions(driver);
		act.doubleClick(button).perform();
//		act.doubleClick(button).build().perform();
		
		//validation : box2 should contains "Welcome"
		String text=box2.getAttribute("value");
		System.out.println("Captured value is: "+text);
		
		if(text.equals("Welcome"))
		{
			System.out.println("Text copied ...");
		}
		else
		{
			System.out.println("Text not copied properly");
		}
		
		
		
		

	}

}
