package day13_DynamicPagination;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicPaginationTable {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo3x.opencartreports.com/admin/index.php");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='input-username']")).sendKeys("demo");
		//mtd-2 
//		WebElement username=driver.findElement(By.xpath("//input[@id='input-username']"));
//		username.clear();  //clear the existing value in the input box
//		username.sendKeys("demo"); // passing demo as username.
		
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("demo");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();
		
		driver.findElement(By.xpath("//a[@class='parent collapsed'][normalize-space()='Customers']")).click(); //customers main menu
		driver.findElement(By.xpath("//ul[@id='collapse5']//a[contains(text(),'Customers')]")).click(); //customers sub menu
		
		String text=driver.findElement(By.xpath("//div[contains(text(),'Pages')]")).getText(); //text = "Showing 1 to 7 of 7 (1 Pages)"
		System.out.println(text.substring(text.indexOf("(")+1 , text.indexOf("Pages")-1)); // 1 //returns number of pages in string format.
		//convert to integer format from string format
		int total_pages=Integer.parseInt(text.substring(text.indexOf("(")+1 , text.indexOf("Pages")-1));
		
		//repeating pages (iterating over pages and clicking one by one till last page)
		for(int p=1;p<=total_pages;p++)   //p=page number
		{
			if(p>1)
			{
				WebElement active_page=driver.findElement(By.xpath("//ul[@class='pagination']//*[text()="+p+"]"));
				active_page.click();
				Thread.sleep(3000);
			}
			//reading data from the particular page.
			
			//1. count number of rows
			int noOfRows=driver.findElements(By.xpath("//table[@class='table table-bordered table-hover']//tbody/tr")).size();
			
			for(int r=1;r<=noOfRows;r++)
			{
				String customerName=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]//td[2]")).getText();
				String emailId=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]//td[3]")).getText();
				String status=driver.findElement(By.xpath("//table[@class='table table-bordered table-hover']//tbody//tr["+r+"]//td[7]")).getText();
				
				System.out.println(customerName+"\t"+emailId+"\t"+status);
			}
		}
		
		
		
		

	}

}
