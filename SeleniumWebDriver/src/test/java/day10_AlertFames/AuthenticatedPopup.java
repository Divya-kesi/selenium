package day10_AlertFames;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AuthenticatedPopup {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		//Syntax for passing Username & Password in URL
		//https://username:password@website.com
		//https://admin:admin@the-internet.herokuapp.com/basic_auth
		
		driver.get("https://admin:admin@the-internet.herokuapp.com/basic_auth");  
		driver.manage().window().maximize();  
		
		

	}

}
