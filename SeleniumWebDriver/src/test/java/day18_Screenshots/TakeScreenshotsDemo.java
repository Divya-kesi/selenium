package day18_Screenshots;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TakeScreenshotsDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
//		ChromeDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		
		//1) Full page screenshot - Take Screenshot interface
//		TakesScreenshot ts = (TakesScreenshot)driver;
//		
//		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
//		File targetfile= new File(System.getProperty("user.dir") + "\\ScreenshotsFolder\\fullpage.png");
//		
//		sourcefile.renameTo(targetfile);  //move sourcefile to targetfile (doesn't copy)
		
		//2) Capture screenshot of specific section - WebElement - Selenium 4 onwards
//		WebElement featuredProducts=driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
//		File sourcefile=featuredProducts.getScreenshotAs(OutputType.FILE);
//		File targetfile=new File(System.getProperty("user.dir") + "\\ScreenshotsFolder\\featureProducts.png");
//		sourcefile.renameTo(targetfile);  //copy sourcefile to targetfile
		
		//3) Capture screenshot of specific Web element
		WebElement logo=driver.findElement(By.xpath("//img[@alt='nopCommerce demo store']"));
		File sourcefile=logo.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("user.dir") + "\\ScreenshotsFolder\\logo.png");
		sourcefile.renameTo(targetfile);  

		driver.quit();
	}

}
