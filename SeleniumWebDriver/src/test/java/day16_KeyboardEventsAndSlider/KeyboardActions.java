package day16_KeyboardEventsAndSlider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class KeyboardActions {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://text-compare.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//textarea[@id='inputText1']")).sendKeys("Welcome");
		
		Actions act = new Actions(driver);
		//Ctrl+A - Selects the text
		act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		//Ctrl+C - Copy the text into clipboard
		act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		//Tab - Shift to 2nd box
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		//Ctrl+V - Paste the text
		act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		
		
//		//ex: Ctrl + Shift + A
//		act.keyDown(Keys.CONTROL).keyDown(Keys.SHIFT).sendKeys("A").keyUp(Keys.SHIFT).keyUp(Keys.CONTROL).perform();
//		//ex: ENTER
//		act.keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
//		act.sendKeys(Keys.ENTER).perform();
//		//ex: SPACE
//		act.keyDown(Keys.SPACE).keyUp(Keys.SPACE).perform();
//		act.sendKeys(Keys.SPACE).perform();
//		//ex: ESCAPE
//		act.keyDown(Keys.ESCAPE).keyUp(Keys.ESCAPE).perform();
//		act.sendKeys(Keys.ESCAPE).perform();
//		//ex: DELETE
//		act.keyDown(Keys.DELETE).keyUp(Keys.DELETE).perform();
//		act.sendKeys(Keys.DELETE).perform();
//		//ex: RETURN (same action as Enter key)
//		act.keyDown(Keys.RETURN).keyUp(Keys.RETURN).perform();
//		act.sendKeys(Keys.RETURN).perform();

	}

}
