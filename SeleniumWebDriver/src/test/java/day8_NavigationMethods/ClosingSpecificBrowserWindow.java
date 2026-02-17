package day8_NavigationMethods;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificBrowserWindow {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[normalize-space()='OrangeHRM, Inc']")).click();
		
		Set<String> windowIDs=driver.getWindowHandles();
		
		//using getTitle
//		for(String winid: windowIDs)
//		{
//			String title=driver.switchTo().window(winid).getTitle();
//			System.out.println(title);
//			Thread.sleep(2000);
			//closing parent browser window.
//			if(title.equals("OrangeHRM"))
//			{
//				driver.close();
//			    break;
//			}
			
			//closing child browser window
//			if(title.equals("Human Resources Management Software | OrangeHRM"))
//			{
//				driver.close();
//				break;
//			}
			
			//closing multiple browser windows
//			if(title.equals("Human Resources Management Software | OrangeHRM") || title.equals("OrangeHRM"))
//			{
//				driver.close();
//			}
//		}
		
		
		//using getCurrentUrl
		for(String winid: windowIDs)
		{
			String url=driver.switchTo().window(winid).getCurrentUrl();
			System.out.println(url);
			Thread.sleep(2000);
			if(url.equals("https://www.orangehrm.com/"))
			{
				driver.close();
				break;
			}
			

	     }
	}

}
