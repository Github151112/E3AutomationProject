package Popup;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FileUploadByUsingSendKeys extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		setUp(20, "https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		Thread.sleep(2000);
		WebElement fileUpload = driver.findElement(By.id("resume"));
		fileUpload.sendKeys("C:\\Users\\AMAN SINGH\\Downloads\\KOMAL CV.pdf");
	}
}
