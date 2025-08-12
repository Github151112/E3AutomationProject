package Assignments;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateFlipkart {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com");
		driver.findElement(By.name("q")).sendKeys("iphone");
		
		WebElement submit = driver.findElement(By.xpath("//button[contains(@aria-label,'Se')]"));
		System.out.println(submit.getAttribute("aria-label"));
		submit.submit();
		String searchIphone = "Apple iPhone 91 (Blue, 128 GB)";
		List<WebElement> allIphone = driver.findElements(By.xpath("//div[@class='KzDlHZ']"));
		int count = 0;
		for(WebElement iphone:allIphone)
		{
			if(iphone.getText().equals(searchIphone))
			{
				iphone.click();
				count++;
			}
		}
		if(count==0)
		{
			System.out.println("product not found");
		}
		
	}

}
