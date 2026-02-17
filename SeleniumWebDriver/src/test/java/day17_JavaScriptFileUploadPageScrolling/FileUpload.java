package day17_JavaScriptFileUploadPageScrolling;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		driver.manage().window().maximize();

		// single file upload
//		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys("C:\\Users\\divya\\Downloads\\Samplefile.txt");
//
//		if (driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("Samplefile.txt")) 
//		{
//			System.out.println("File is sucessfully uploaded");
//		} 
//		else 
//		{
//			System.out.println("Upload failed");
//		}
		
		//multiple files upload
		String file1="C:\\\\Users\\\\divya\\\\Downloads\\\\Samplefile.txt";
		String file2="C:\\\\Users\\\\divya\\\\Downloads\\\\Samplefile2.txt";
		driver.findElement(By.xpath("//input[@id='filesToUpload']")).sendKeys(file1+"\n"+file2);
		
		int noOfFilesUploaded=driver.findElements(By.xpath("//ul[@id='fileList']//li")).size();
		
		//validation 1 - Number of files
		if(noOfFilesUploaded==2)
		{
			System.out.println("All files are uploaded");
		}
		else
		{
			System.out.println("files not uploaded or incorrect files uploaded");
		}
		//validation 2 - validate file names
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li[1]")).getText().equals("Samplefile.txt")
			&& driver.findElement(By.xpath("//ul[@id='fileList']//li[2]")).getText().equals("Samplefile2.txt"))
		{
			System.out.println("file names are matching..");
		}
		else
		{
			System.out.println("Files are not matching");
		}
		

	}

}
