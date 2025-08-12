package synchronization;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWait extends BaseClass {
	public static void main(String[] args) {
		setUp(20, "https://shoppersstack.com/products_page/25");
		driver.findElement(By.id("Check Delivery")).sendKeys("132103");
		// use explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("Check")))).click();
		wait.pollingEvery(Duration.ofSeconds(2));
		/**
		 * use fluent wait FluentWait fwait = new FluentWait(driver);
		 * fwait.withTimeout(Duration.ofSeconds(5));
		 * fwait.pollingEvery(Duration.ofSeconds(2));
		 * fwait.ignoring(TimeoutException.class);
		 * fwait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("Check"))));
		 */

		WebElement errorMsg = driver.findElement(By.xpath("//p[text()='Not Deliveriable.']"));
		if (errorMsg.isDisplayed())
			System.out.println("check button is clicked");
		else
			System.out.println("check button is not clicked");

		tearDown();

	}

}
