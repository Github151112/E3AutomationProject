package Assignments;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

public class FlipkartIPhoneTitles {

	public static void main(String[] args) {

		// Setup ChromeDriver
		WebDriver driver = new ChromeDriver();

		// Maximize window and set wait
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Open Flipkart
		driver.get("https://www.flipkart.com");

		// Search for iPhone
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("iPhone", Keys.ENTER);

		// Store unique titles
		Set<String> allIphoneNames = new LinkedHashSet<>();

		while (true) {
			try {
				// Try both selectors: List View and Grid View
				List<WebElement> titleElements = new ArrayList<>();

				// Wait for results
				wait.until(ExpectedConditions.or(
						ExpectedConditions.presenceOfElementLocated(By.cssSelector("div._4rR01T")),
						ExpectedConditions.presenceOfElementLocated(By.cssSelector("a.IRpwTa"))));

				// Collect both if present
				titleElements.addAll(driver.findElements(By.cssSelector("div._4rR01T"))); // List view
				titleElements.addAll(driver.findElements(By.cssSelector("a.IRpwTa"))); // Grid view

				// Extract and filter iPhone titles
				List<String> iPhoneNames = titleElements.stream().map(WebElement::getText)
						.filter(text -> !text.isEmpty() && text.toLowerCase().contains("iphone"))
						.collect(Collectors.toList());

				allIphoneNames.addAll(iPhoneNames);

			} catch (Exception e) {
				System.out.println("Could not find product titles on this page.");
				break;
			}

			// Try clicking "Next" page button
			try {
				WebElement nextBtn = wait
						.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(), 'Next')]")));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextBtn);
				nextBtn.click();
			} catch (Exception e) {
				System.out.println("Reached last page or 'Next' button not found.");
				break;
			}
		}

		// Print the results
		System.out.println("\nCollected iPhone Product Titles:");
		allIphoneNames.forEach(System.out::println);

		driver.quit();
	}
}
