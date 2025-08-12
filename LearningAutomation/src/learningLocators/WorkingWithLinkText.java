package learningLocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithLinkText {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
	
		WebElement fp = driver.findElement(By.partialLinkText("Forgotten"));
		fp.click();
		
		WebElement email = driver.findElement(By.id("identify_email"));
		email.sendKeys("aman@gmail.com");
		
		
	}
}
