package Assignments;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegisterFunctionality {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		// click on register link
		WebElement registerLink = driver.findElement(By.className("ico-register"));
		registerLink.click();
		Thread.sleep(2000);
		// select the male option
		WebElement gender = driver.findElement(By.id("gender-male"));
		gender.click();
		Thread.sleep(2000);
		// enter the first name
		WebElement fn = driver.findElement(By.id("FirstName"));
		fn.sendKeys("anupam");
		Thread.sleep(2000);
		// enter the last name
		WebElement ln = driver.findElement(By.id("LastName"));
		ln.sendKeys("kumar");
		Thread.sleep(2000);
		WebElement email = driver.findElement(By.id("Email"));
		email.sendKeys(R.getRandomEmail());
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.id("Password"));
		password.sendKeys("password@123");
		Thread.sleep(2000);
		WebElement confirmPassword = driver.findElement(By.id("ConfirmPassword"));
		confirmPassword.sendKeys("password@123");
		Thread.sleep(2000);
		WebElement registerButton = driver.findElement(By.id("register-button"));
		registerButton.click();
		Thread.sleep(2000);
		driver.quit();
	}

}
