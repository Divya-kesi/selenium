package day12_StaticWebTable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaticTableDemo {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1)find total number of rows in a table
		
		//mtd-1 - multiple tables
//		List<WebElement> rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr"));
//		System.out.println(rows.size());
		//mtd-2 - multiple tables
		int rows=driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
//		System.out.println("number of rows in table : "+rows);
		
		//mtd-3 (using tagname) - use only if you have single table in webpage.
//		int rows=driver.findElements(By.tagName("tr")).size();
//		System.out.println(rows);
		
		//2) find total number of columns in a table
		//mtd-1 - multiple tables
		int columns=driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();	
//		System.out.println("number of columns : "+columns);
		//mtd-2 - multiple tables
//		int columns=driver.findElements(By.xpath("//table[@name='BookTable']//tr[1]//th")).size();
//		System.out.println("number of columns : "+columns);
		
		//mtd-3 (using tagname) - use only if you have single table in webpage.
//		int cols=driver.findElements(By.tagName("th")).size();
//		System.out.println("number of columns : "+cols);
		
		//3) Read data from specific row and column
		//ex: capture data from 5th row & 1st column - Master In Selenium
//		String bookname=driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]//td[1]")).getText();
//		System.out.println(bookname);
		//ex: capture data from 7th row & 3rd column - Javascript
//		String subject=driver.findElement(By.xpath("//table[@name='BookTable']//tr[7]//td[3]")).getText();
//		System.out.println(subject);
		
		//4) read the data from all the rows and columns
//		System.out.println("BookName"+"\t"+"Author"+"\t"+"Subject"+"\t"+"Price");
//		for(int r=2;r<=rows;r++)
//		{
//			for(int c=1;c<=columns;c++)
//			{
//				String value=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td["+c+"]")).getText();
//				System.out.print(value+"\t");
//			}
//			System.out.println();
//		}
		
		//5) Print Booknames whose author is Mukesh (conditional based)
//		for(int r=2;r<=rows;r++)
//		{
//			String authorNames=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[2]")).getText();
////			System.out.println(authorNames);
//			if(authorNames.equals("Mukesh"))
//			{
//				String bookname=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[1]")).getText();
//				System.out.println(bookname+"\t"+authorNames);
//			}
//		}
		
		//6) Find total price of all the books
		int total=0;
		for(int r=2;r<=rows;r++)
		{
			String price=driver.findElement(By.xpath("//table[@name='BookTable']//tr["+r+"]//td[4]")).getText();
			total=total+Integer.parseInt(price);	//convert price from String format to integer format
		}
		System.out.println("Total price of all books: "+total);

		
		
		
		
		
		

	}

}
