package learningLocators;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithName {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.instagram.com/");
		Thread.sleep(2000);
		//identify the username
		WebElement username = driver.findElement(By.name("username"));
		username.sendKeys("85855555555");
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("123456");
		Thread.sleep(2000);
	
		String className1  = "_acap";
		String className2 = "_aswr";
		
		try {
			driver.findElement(By.className(className1)).click();
		}
		catch (NoSuchElementException e) {
			driver.findElement(By.className(className2)).click();
		}
		
		
		
	}

}
