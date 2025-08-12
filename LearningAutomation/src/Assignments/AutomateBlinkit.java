package Assignments;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class AutomateBlinkit {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.blinkit.com");

		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("qspider gurugram");

		driver.findElement(By.cssSelector("div[class='LocationSearchList__LocationLabel-sc-93rfr7-2 FUlwF']")).click();
		
		

	}

}
