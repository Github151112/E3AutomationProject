package Assignments;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class AutomatePaytm {
	static String month$year = "June 2026";
	static int day = 15;
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://www.paytm.com");
		
		driver.findElement(By.xpath("//span[@id='srcCode']")).click();
	
		driver.findElement(By.xpath("//input[@id='text-box']")).sendKeys("mumbai");
		
		driver.findElement(By.xpath("//div[text()='Chhatrapati Shivaji Maharaj Airport']")).click();
		
		driver.findElement(By.id("destCode")).click();
		
		driver.findElement(By.xpath("//input[@id='text-box']")).sendKeys("delhi");
		
		driver.findElement(By.xpath("//div[text()='DEL']")).click();
		
		driver.findElement(By.xpath("//span[@id='departureDate']")).click();
		
		for (;;) {
			try {
				driver.findElement(By.xpath("//td[text()='" + month$year
						+ "']/ancestor::table[@class='calendar']/descendant::div[text()='" + day + "']")).click();
				break;
			} catch (Exception e) {
				driver.findElement(By.xpath("//i[@class='fCLnC _1MMxa']")).click();
			}
		}
		
		driver.findElement(By.xpath("//div[@id='travellerClass']")).click();
		driver.findElement(By.xpath("//div[text()='Adults']/../../..//div[@class='_2auO1']")).click();
		
		driver.findElement(By.xpath("//div[text()='Done']")).click();
		
		driver.findElement(By.id("flightSearch")).click();
		
		List<WebElement> allFlightDetails = driver.findElements(By.xpath("//div[@class='RUIwe']"));
		
		for(int i=0;i<allFlightDetails.size();i++)
		{
			System.out.println(allFlightDetails.get(i).getText());
			System.out.println("------------------------------------------------");
		}
	}

}
