package launchBrowser;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AutomateFacebook {

	public static void main(String[] args) throws InterruptedException {

		//launch the browser
		WebDriver driver = new ChromeDriver();
		//maximize it
		driver.manage().window().maximize();
		//launch the application
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		WebElement usernameTextField = driver.findElement(By.id("email"));
		usernameTextField.sendKeys("78945622331");
		Thread.sleep(2000);
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("hgvfcdxsdfghj");
		Thread.sleep(2000);
		WebElement loginButton = driver.findElement(By.name("login"));
		loginButton.click();
		Thread.sleep(8000);
		driver.close();

	}

}
