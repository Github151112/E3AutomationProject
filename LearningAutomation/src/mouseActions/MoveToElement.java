package mouseActions;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MoveToElement {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.paytm.com");
		Actions a = new Actions(driver);
		a.moveToElement(driver.findElement(By.xpath("//li[text()='Ticket Booking']"))).perform();
		driver.findElement(By.linkText("Movie Tickets")).click();

		String parent = driver.getWindowHandle();
		System.out.println(parent);

		Set<String> allId = driver.getWindowHandles();
		System.out.println(allId);

		for (String id : allId) {
			driver.switchTo().window(id);
			if (driver.getTitle().equals("Movie Ticket Booking Online - Fast, Easy and Reliable | District")) {
				break;
			}
		}

		driver.findElement(By.xpath("//img[@alt='redirection-popup']")).click();

	}

}
