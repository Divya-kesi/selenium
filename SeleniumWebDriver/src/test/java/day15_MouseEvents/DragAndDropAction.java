package day15_MouseEvents;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDropAction {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("http://dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		WebElement rome=driver.findElement(By.xpath("//div[@id='box6'][contains(text(),'Rome')]")); //source element
		WebElement italy=driver.findElement(By.xpath("//div[@id='box106'][contains(text(),'Italy')]")); //target element
		
		//Drag and Drop Action
		act.dragAndDrop(rome, italy).perform();
//		act.dragAndDrop(rome, italy).build().perform();
		
		WebElement washington=driver.findElement(By.xpath("//div[@id='box3']")); //source
		WebElement unitedStates=driver.findElement(By.xpath("//div[@id='box103']")); //target
		
		//Drag and Drop Action
		act.dragAndDrop(washington, unitedStates).perform();
		
		Thread.sleep(5000);
		
		//reverting back
		WebElement capitals=driver.findElement(By.xpath("//div[@id='capitals']")); //target // capitals box
		act.dragAndDrop(washington, capitals).perform();   //washington back to original place.
		
		

	}

}
