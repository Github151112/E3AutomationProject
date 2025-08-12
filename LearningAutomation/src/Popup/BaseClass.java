package Popup;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {

	static WebDriver driver;
	static String baseUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";

	public static String getBaseUrl() {
		return baseUrl;
	}

	public static void setUp(int seconds, String url) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
		driver.get(url);
	}

	public static void verifyUrl() {
		if (driver.getCurrentUrl().equals("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login")) {
			System.out.println("url is correct we can move to login scenario");
		} else {
			System.out.println("url is wrong");
		}
	}

	public static void login(String username, String password) {
		driver.findElement(By.name("username")).sendKeys(username);
		driver.findElement(By.name("password")).sendKeys(password);
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();
	}

	public static void verifyHomePage() {
		WebElement dashBoard = driver.findElement(By.xpath("//h6[text()='Dashboard']"));
		if (dashBoard.isDisplayed()) {
			System.out.println("home page is visible we can move to next step");
		} else {
			System.out.println("home page is not displayed");
		}
	}

	public static void tearDown() {
		driver.quit();
	}
	
	public static void toUploadFile(String path) throws AWTException
	{
		StringSelection path1 = new StringSelection(path);
		// get the clipboard
		Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
		cb.setContents(path1, null);
		// PASTE
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyPress(KeyEvent.VK_V);
		r.keyRelease(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_V);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
	}

}
