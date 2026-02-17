package day19_BrokenLinks;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AssignmentShadowDOM {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://dev.automationtesting.in/shadow-dom");
		driver.manage().window().maximize();
		
		//Shadow Element 
		//This Element is inside single shadow DOM.

		SearchContext shadow = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);
		WebElement shadowEle=shadow.findElement(By.cssSelector("#shadow-element"));
		System.out.println(shadowEle.getText());
		
		//Nested Shadow Element
		//This Element is inside 2 nested shadow DOM.

		SearchContext shadow0 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);
		SearchContext shadow1 = shadow0.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);
		WebElement nestedshadowEle=shadow1.findElement(By.cssSelector("#nested-shadow-element"));
		System.out.println(nestedshadowEle.getText());
		
		//Multi nested shadow element
		//This Element is inside 3 nested shadow DOM.

		SearchContext shadow00 = driver.findElement(By.cssSelector("#shadow-root")).getShadowRoot();
		Thread.sleep(1000);
		SearchContext shadow11 = shadow00.findElement(By.cssSelector("#inner-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);
		SearchContext shadow2 = shadow11.findElement(By.cssSelector("#nested-shadow-dom")).getShadowRoot();
		Thread.sleep(1000);
		WebElement multinestedShaEle=shadow2.findElement(By.cssSelector("#multi-nested-shadow-element"));
		System.out.println(multinestedShaEle.getText());

	}

}
