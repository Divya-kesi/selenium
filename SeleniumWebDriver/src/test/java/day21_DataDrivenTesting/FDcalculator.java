package day21_DataDrivenTesting;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
//***Data Driven Test Case***
public class FDcalculator {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.moneycontrol.com/fixed-income/calculator/state-bank-of-india-sbi/fixed-deposit-calculator-SBI-BSB001.html");
		driver.manage().window().maximize();
		
		//Test data file path
		String filePath=System.getProperty("user.dir")+"\\src\\Test data\\caldata.xlsx";
		
		//Row count in excel file
		int rows=ExcelUtils.getRowCount(filePath, "Sheet1");
		
		//reading rows
		for(int r=1;r<=rows;r++)
		{
			//1) read data from excel
			
			String principal_amount=ExcelUtils.getCellData(filePath, "Sheet1", r, 0);
			String rateOfInterest=ExcelUtils.getCellData(filePath, "Sheet1", r, 1);
			String periodNum=ExcelUtils.getCellData(filePath, "Sheet1", r, 2);
			String periodTime=ExcelUtils.getCellData(filePath, "Sheet1", r, 3);
			String frequency=ExcelUtils.getCellData(filePath, "Sheet1", r, 4);
			String Expected_maturityValue=ExcelUtils.getCellData(filePath, "Sheet1", r, 5);
			
			//2) pass above data into application
			
			driver.findElement(By.xpath("//input[@id='principal']")).sendKeys(principal_amount);
			driver.findElement(By.xpath("//input[@id='interest']")).sendKeys(rateOfInterest);
			driver.findElement(By.xpath("//input[@id='tenure']")).sendKeys(periodNum);
			// As it is a dropdown, use Select class object
			Select periodTime_dropdown = new Select(driver.findElement(By.xpath("//select[@id='tenurePeriod']")));
			periodTime_dropdown.selectByVisibleText(periodTime);
			// As it is a dropdown, use Select class object
			Select frequency_dropdown= new Select(driver.findElement(By.xpath("//select[@id='frequency']")));
			frequency_dropdown.selectByVisibleText(frequency);
			
			//click on Calculate button

//			driver.findElement(By.xpath("//div[@class='CTR PT15']/a[1]/img")).click();
			WebElement web=driver.findElement(By.xpath("//div[@class='CTR PT15']/a[1]/img"));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", web);
			

			//3) validation
			String Actual_maturityValue=driver.findElement(By.xpath("//span[@id='resp_matval']//strong")).getText();
			if(Double.parseDouble(Expected_maturityValue) == Double.parseDouble(Actual_maturityValue))
			{
				System.out.println("Test Passed");   //printed in the console window- Test Passed
				ExcelUtils.setCellData(filePath, "Sheet1", r, 7, "Passed");   //write results back into the same excel file.
				ExcelUtils.fillGreenColor(filePath, "Sheet1", r, 7);  //fill green colour in Results cell
			}
			else
			{
				System.out.println("Test Failed");  //printed in the console window- Test Failed
				ExcelUtils.setCellData(filePath, "Sheet1", r, 7, "Failed");   //write results back into the same excel file.
				ExcelUtils.fillRedColor(filePath, "Sheet1", r, 7); //fill red colour in Results cell
			}
			
			Thread.sleep(3000);
//			driver.findElement(By.xpath("//img[@class='PL5']")).click(); //clicked on 'Clear' button
			WebElement web1= driver.findElement(By.xpath("//img[@class='PL5']")); 
			js.executeScript("arguments[0].click();", web1); //clicked on 'Clear' button
			
		}//ending of for loop
		driver.quit();
		
	}

}
