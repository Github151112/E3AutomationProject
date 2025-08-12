package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateWebDriver {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.ksrtc.in");
		
		
		driver.findElement(By.xpath("//span[text()='Select Departure City']")).click();
		driver.findElement(By.xpath("(//input[@placeholder='Search Your City Name'])[1]")).sendKeys("Mangalore");
		driver.findElement(By.xpath("//em[text()='Mangalore']")).click();
	
	
	}

}
