package Assignments;

import java.time.Duration;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartIphoneScraper {

	public static void main(String[] args) throws InterruptedException {

		// Setup ChromeDriver
		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Open Flipkart
		driver.get("https://www.flipkart.com");

		// Search for "iPhone"
		WebElement searchBox = driver.findElement(By.name("q"));
		searchBox.sendKeys("iPhone", Keys.ENTER);

		// Use Set to store unique iPhone names
		Set<String> allIphoneNames = new LinkedHashSet<>();

		while (true) {
			Thread.sleep(2000); // Give time for page to load

			// Try to get product titles (list view or grid view)
			List<WebElement> productTitles = driver.findElements(By.cssSelector("div._4rR01T")); // List view
			if (productTitles.isEmpty()) {
				productTitles = driver.findElements(By.cssSelector("a.IRpwTa")); // Grid view
			}

			// Collect product names
			for (WebElement product : productTitles) {
				String name = product.getText().trim();
				if (!name.isEmpty() && name.toLowerCase().contains("iphone")) {
					allIphoneNames.add(name);
				}
			}

			// Try to find and click the "Next" button
			try {
				WebElement nextBtn = driver.findElement(By.xpath("//a[contains(text(),'Next')]"));
				((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", nextBtn);
				nextBtn.click();
			} catch (Exception e) {
				// No Next button found - exit loop
				System.out.println("Reached last page.");
				break;
			}
		}

		// Print all collected iPhone names
		System.out.println("\nAll iPhone Products on Flipkart:");
		allIphoneNames.forEach(System.out::println);

		driver.quit();
	}
}
