package day8_NavigationMethods;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleBrowserWindows {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowIDs=driver.getWindowHandles();
		
		//Approach 1 - convert this set collection into list collection.
//		List<String> windowList = new ArrayList(windowIDs);  
//		String parentID=windowList.get(0);
//		String childID=windowList.get(1);
		
//		System.out.println(driver.getTitle());   //parent window title it returns as driver is still focused on parent window.
		
//		//switch to child window
//		driver.switchTo().window(childID);
//		System.out.println(driver.getTitle());
		
//		//switch to parent window
//		driver.switchTo().window(parentID);
//		System.out.println(driver.getTitle());
		
		//Approach - 2 - using enhanced for loop
//		for(String winID: windowIDs)
//		{
//			String title=driver.switchTo().window(winID).getTitle();
//			
//			if(title.equals("OrangeHRM"))
//			{
//				System.out.println(driver.getCurrentUrl());
//				//perform some validations on parent window.
//			}
//			else
//			{
//				System.out.println(driver.getCurrentUrl());
//			}
//		}
		
		//Approach 3 - using Iterator
		Iterator<String> iterator = windowIDs.iterator();
		while (iterator.hasNext()) {
		    String winID = iterator.next();
		    String title = driver.switchTo().window(winID).getTitle();
		    
		    if (title.equals("OrangeHRM")) {
		        System.out.println(driver.getCurrentUrl());
		        // Perform validations on the parent window
		    } else {
		        System.out.println(driver.getCurrentUrl());
		    }
		}
		

	}

}
