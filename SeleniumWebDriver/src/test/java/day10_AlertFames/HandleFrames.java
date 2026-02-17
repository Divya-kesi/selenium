package day10_AlertFames;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandleFrames {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://ui.vision/demo/webtest/frames/");
		driver.manage().window().maximize();
		
		//Frame1
		WebElement frame1= driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		driver.switchTo().frame(frame1); //frame(WebElement)  //switch to frame1
		driver.findElement(By.xpath("//input[@name='mytext1']")).sendKeys("Welcome");  //locate element , perform action.
		
		driver.switchTo().defaultContent();  //go back to main webpage
		
		//Frame2
		WebElement frame2=driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		driver.switchTo().frame(frame2);   //frame(WebElement)  //switch to frame2
		driver.findElement(By.xpath("//input[@name='mytext2']")).sendKeys("Automation");  //locate element, perform action
		
		driver.switchTo().defaultContent();  //go back to main webpage
		
		//Frame3
		WebElement frame3=driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		driver.switchTo().frame(frame3);  //switch to frame 3
		driver.findElement(By.xpath("//input[@name='mytext3']")).sendKeys("programming"); //locate element, perform action
		
		Thread.sleep(5000);
		
		//switch to inner frame (part of frame3)
		driver.switchTo().frame(0);   //frame(index) - index starts from '0' //switched to inner frame.
		driver.findElement(By.xpath("//div[@id='i6']//div[@class='AB7Lab Id5V1']")).click();  //click action as it's radio button.
		
		Thread.sleep(5000);
		
		// Switch back to the parent frame (frame3)
		driver.switchTo().parentFrame();
		WebElement frame3Input=driver.findElement(By.xpath("//input[@name='mytext3']"));
		frame3Input.clear(); // Clear existing text ("programming")
		frame3Input.sendKeys("Back to Parent Frame"); // Set new text
		
		driver.switchTo().defaultContent(); //go back to main webpage
		
		//Frame5
		WebElement frame5= driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		driver.switchTo().frame(frame5);
		driver.findElement(By.xpath("//input[@name='mytext5']")).sendKeys("Game");
		driver.findElement(By.linkText("https://a9t9.com")).click();
		Boolean logo=driver.findElement(By.xpath("//img[@alt='Ui.Vision by a9t9 software - Image-Driven Automation']")).isDisplayed();
		System.out.println("logo is displayed: "+logo);

		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
