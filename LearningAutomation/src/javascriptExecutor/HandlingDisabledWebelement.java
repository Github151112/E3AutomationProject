package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class HandlingDisabledWebelement extends BaseClass {

	public static void main(String[] args) throws InterruptedException {

		setUp(20, "https://demoapps.qspiders.com/ui?scenario=1");
		
		driver.findElement(By.xpath("//li[text()='Disabled']")).click();
		
		Thread.sleep(3000);
		
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].value='Aman singh'",driver.findElement(By.id("name")));

	}

}
