package day16_KeyboardEventsAndSlider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SliderDemo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		driver.manage().window().maximize();
		
		Actions act = new Actions(driver);
		
		//min slider
		WebElement min_slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[1]"));
//		System.out.println("Default Location of the minimum slider : "+ min_slider.getLocation()); //(59, 293) //(x,y)
		
//		System.out.println(min_slider.getLocation().getX());   //x-axis value   //59
//		System.out.println(min_slider.getLocation().getY());   //y-axis value   //293
		
		act.dragAndDropBy(min_slider, 100, 0).perform();  
		System.out.println("Location of the minimum slider after moving : "+ min_slider.getLocation()); //(158, 293) //(x,y)
		
		//max slider
		WebElement max_slider=driver.findElement(By.xpath("//div[@id='slider-range']//span[2]"));
		System.out.println("Default Location of the max slider : "+max_slider.getLocation());  //(510, 293) //(x,y)
		act.dragAndDropBy(max_slider, -200, 0).perform();
		System.out.println("Location of the max slider after moving : "+max_slider.getLocation()); //(311, 293)
		
		Point point=min_slider.getLocation();
		System.out.println(point.getX());


	}

}
