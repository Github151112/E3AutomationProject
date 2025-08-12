package takingScreenshots;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.google.common.io.Files;

public class TakingScreenshotOfParticularWebelement {
	public static void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.swiggy.com");
		WebElement element = driver.findElement(By.xpath("//img[contains(@src,'Cake.png')]"));
		File src = element.getScreenshotAs(OutputType.FILE);
		File dest = new File("./screenshot/cake.png");
		Files.copy(src, dest);
	}

}
