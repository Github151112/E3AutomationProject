package mouseActions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.paytm.com");
		Thread.sleep(2000);
		
		Actions a = new Actions(driver);
		a.contextClick(driver.findElement(By.xpath("//img[@alt='Download App']"))).perform();
		
	}

}
