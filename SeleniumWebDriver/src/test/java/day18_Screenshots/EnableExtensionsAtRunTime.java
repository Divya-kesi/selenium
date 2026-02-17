package day18_Screenshots;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtensionsAtRunTime {

	public static void main(String[] args) {
		
		//Selector Hub plugin 
//		ChromeOptions options = new ChromeOptions();
//		
//		File crx_file = new File("C:\\Users\\divya\\Downloads\\CRX files\\SelectorsHub-XPath-Helper-Chrome-Web-Store.crx");  //File Object
//		
//		options.addExtensions(crx_file);
//		
//		WebDriver driver = new ChromeDriver(options);
//		
//		driver.get("https://text-compare.com/");

		//Blocking ads plugin
		
		ChromeOptions options = new ChromeOptions();
		
		File crx_file = new File("C:\\Users\\divya\\Downloads\\CRX files\\uBlock-Chrome-Web-Store.crx");
		options.addExtensions(crx_file);
		
		WebDriver driver = new ChromeDriver(options);
		driver.get("https://text-compare.com/");
		
		

	}

}
