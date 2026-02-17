package day19_BrokenLinks;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//1) Link    href="https://xyz.com"
//2) https://xyz.com ---> server ---> status code
//3)  status code>=400   broken link
// status code <400   not a broken link

public class BrokenLinksDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();

		// Capture all the links from the website
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total number of links: " + links.size());

		int noOfBrokenLinks = 0;
		for (WebElement linkElement : links) {
			String hrefAttValue = linkElement.getAttribute("href"); // return value of the href attribute

			if (hrefAttValue == null || hrefAttValue.isEmpty()) {
				System.out.println("href attribute value is null or empty. So not possible to check.");
				continue;
			}

			// Hit URL to the Server
			try {
				URL linkURL = new URL(hrefAttValue); // Convert href value from String to URL format
				HttpURLConnection connlinkURL = (HttpURLConnection) linkURL.openConnection(); // open connection to the
																								// server
				connlinkURL.connect(); // connect to the server and send request to the server.
				if (connlinkURL.getResponseCode() >= 400) {
					System.out.println(hrefAttValue + " ===> Broken Link");
					noOfBrokenLinks++;
				} else {
					System.out.println(hrefAttValue + " ===> Not a broken link");
				}
			} catch (Exception e) {

			}

		}
		System.out.println("Number of Broken Links: " + noOfBrokenLinks);

	}

}
