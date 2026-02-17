package day16_KeyboardEventsAndSlider;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLinkInNewTab {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();

		WebElement regLink = driver.findElement(By.xpath("//a[normalize-space()='Register']"));
//		regLink.click(); //accessing from WebElement, do not allow parameters. //opens registration in same page , home page gone.

		Actions act = new Actions(driver);
		// Control + click ---> Opens in new tab
		act.keyDown(Keys.CONTROL).click(regLink).keyUp(Keys.CONTROL).perform();

		// switching to registration page
//		Set<String> ids=driver.getWindowHandles(); //window id's of both the pages
//		List<String> id = new ArrayList(ids);   //convert set collection to Array List
		// mtd-2
		List<String> id = new ArrayList(driver.getWindowHandles()); // convert set collection to array list
//		String reg=id.get(1);
//		driver.switchTo().window(reg);
		// mtd-2
		driver.switchTo().window(id.get(1)); // switch to registration page

		// perform actions in registration page
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("Lavanya");

		driver.switchTo().window(id.get(0)); // switch to Home page
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("TShirts");

	}

}
