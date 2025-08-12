package webdriverMethods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithGetCurrentUrl {

	public static void main(String[] args) {

		// open the browser
		WebDriver driver = new ChromeDriver();
		// get the size
		Dimension d = driver.manage().window().getSize();
		System.out.println(d);
		//get the position
		Point p = driver.manage().window().getPosition();
		System.out.println(p);
		
		//set the size
		Dimension d1 = new Dimension(350, 550);
		driver.manage().window().setSize(d1);
		
		//set the position
		Point p1 =new Point(80, 80);
		driver.manage().window().setPosition(p1);
		

		// navigate the application
		driver.get("https://www.zomato.com");

//		String actualUrl = driver.getCurrentUrl();
//		String expectedUrl = "https://www.zomato.com/";
//
//		if (actualUrl.equals(expectedUrl))
//			System.out.println("url is correct");
//		else
//			System.out.println("url is wrong");
//
//		String sourceCode = driver.getPageSource();
//		System.out.println(sourceCode);

	}

}
