package webdriverMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WorkingWithCloseAndQuit {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://omayo.blogspot.com/");
		Thread.sleep(5000);
		// click on link
		
		driver.findElement(By.linkText("Open a popup window")).click();
		
		Thread.sleep(5000);
		
		//it will always parent
		driver.close();
		
		//it will close parent as well as child
		driver.quit();
	}

}
