package day13_DynamicPagination;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PaginationAssign3 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//dynamic web table
		int rows=driver.findElements(By.xpath("//table[@id='taskTable']//tbody//tr")).size();
		
		for(int r=1;r<=rows;r++)
		{
			String name=driver.findElement(By.xpath("//table[@id='taskTable']//tbody//tr["+r+"]//td[1]")).getText();
			String cpu=driver.findElement(By.xpath("//table[@id='taskTable']//tbody//tr["+r+"]//td[contains(text(),'%')]")).getText();
			System.out.println(name+"\t"+cpu);
			
			if(name.equals("Chrome"))
			{
				String cpuload=driver.findElement(By.xpath("//strong[@class='chrome-cpu']")).getText();
				if(cpuload.equals(cpu))
				{
					System.out.println("CPU load of Chrome process : Passed "+cpuload);
				}
			}
		}
		
		//pagination web table
//		int total_pages=driver.findElements(By.xpath("//ul[@class='pagination']//li")).size();
//		System.out.println(total_pages);
//		
//		for(int p=1;p<=total_pages;p++)
//		{
//			if(p>1)
//			{
//				driver.findElement(By.xpath("//ul[@class='pagination']//li["+p+"]")).click();
//				Thread.sleep(3000);
//			}
//			int rows=driver.findElements(By.xpath("//table[@id='productTable']//tbody//tr")).size();
//			for(int r=1;r<=rows;r++)
//			{
//				String name=driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[2]")).getText();
//				String price=driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//td[3]")).getText();
//				WebElement select=driver.findElement(By.xpath("//table[@id='productTable']//tbody//tr["+r+"]//input[contains(@type,'checkbox')]"));
//				select.click();
//				
//				System.out.println(name+"\t"+price+"\t"+select.isEnabled());
//			}
//			
//		}
		

		

	}

}
