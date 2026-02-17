package day15_MouseEvents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class ActionInterface {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

		driver.get("https://swisnl.github.io/jQuery-contextMenu/demo.html");
		driver.manage().window().maximize();

		WebElement button = driver.findElement(By.xpath("//span[@class='context-menu-one btn btn-neutral']"));

		// Actions class object
		Actions act = new Actions(driver);
		
		Action myaction=act.contextClick(button).build();  //building/creating an action and storing it into a variable
		
		myaction.perform(); // we are performing/ completing an action
		

	}

}
