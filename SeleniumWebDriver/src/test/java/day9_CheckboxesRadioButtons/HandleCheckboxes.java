package day9_CheckboxesRadioButtons;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandleCheckboxes {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver=new ChromeDriver();  //WebDriver instance
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		
		//1) Select the checkbox
//		WebElement checkbox=driver.findElement(By.xpath("//input[@id='sunday']"));
//		System.out.println("Before Selection : " + checkbox.isSelected());
//		checkbox.click();   //Select the checkbox
//		System.out.println("After Selection : " + checkbox.isSelected());
		
		//2)Capturing all the checkboxes and finding the size.
		List<WebElement> checkboxes= driver.findElements(By.xpath("//input[@class='form-check-input' and @type='checkbox']"));
		System.out.println("Number of checkboxes : "+checkboxes.size());
		
		//3) Selecting all the checkboxes
		//using normal for loop
//		for(int i=0; i<checkboxes.size(); i++)
//		{
//			checkboxes.get(i).click();		
//		}
		//using enhanced for loop
//		for(WebElement chkbox: checkboxes)
//		{
//			chkbox.click();
//		}

		//4)Select last 3 checkboxes
		//total number of checkboxes - how many checkboxes you want to select = starting index
		// 7 - 3 = 4 = i
//		for(int i=4; i<checkboxes.size(); i++)
//		{
//			checkboxes.get(i).click();
//		}
		
		//5)Select first 3 checkboxes
//		for(int i=0; i<3; i++)   //condition i<=2 also correct
//		{
//			checkboxes.get(i).click();
//		}
//		Thread.sleep(5000);
		
		//6)Select/unselect checkboxes
		//enhanced for loop - as we are working on all the checkboxes.
//		for(WebElement chkbox :checkboxes)
//		{
//			if(chkbox.isSelected())  //true
//			{
//			chkbox.click();    //unselect the checkbox
//			}
//			else    //false
//			{
//				chkbox.click();   //select the checkbox
//			}
//		}
//		
//		Thread.sleep(5000);
//		
//		for(WebElement chkbox :checkboxes)
//		{
//			if(chkbox.isSelected())  //true
//			{
//			chkbox.click();    //unselect the checkbox
//			}
//			else    //false
//			{
//				chkbox.click();   //select the checkbox
//			}
//		}
		
		//7)Select specific checkboxes randomly
//		for(int i=0; i<checkboxes.size();i++)
//		{
//			if(i==1 || i==3 || i==6)
//			{
//				checkboxes.get(i).click();
//			}
//		}
		
		//8)Selecting checkboxes based on the value
		String weekname="Saturday";
		
		switch(weekname)
		{
		case "Sunday" : driver.findElement(By.xpath("//input[@id='sunday']")).click();
		                break;
		case "Monday" : driver.findElement(By.xpath("//input[@id='monday']")).click();
                        break;
		case "Tuesday" : driver.findElement(By.xpath("//input[@id='tuesday']")).click();
                        break;
		case "Wednesday" : driver.findElement(By.xpath("//input[@id='wednesday']")).click();
                        break;
		case "Thursday" : driver.findElement(By.xpath("//input[@id='thursday']")).click();
                        break;
		case "Friday" : driver.findElement(By.xpath("//input[@id='friday']")).click();
                        break;
		case "Saturday" : driver.findElement(By.xpath("//input[@id='saturday']")).click();
                        break;
        default : System.out.println("Invalid weekname");
		}

	}

}
