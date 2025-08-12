package Iframes;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithIframe {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://demoapps.qspiders.com/ui/frames?sublist=0");
		Thread.sleep(3000);
		// 1st way
		driver.switchTo().frame(0);
		//2nd way
		driver.switchTo().frame("frame1");
		//3rd way
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='w-full h-96']")));
		Thread.sleep(3000);
		driver.findElement(By.id("username")).sendKeys("aman@123");
		// if u want to switch to the parent frame
		driver.switchTo().parentFrame();
		//if u want to switch directly from inner frame to the main page
		driver.switchTo().defaultContent();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//section[text()='Web Eleme']")).click();
	}

}
