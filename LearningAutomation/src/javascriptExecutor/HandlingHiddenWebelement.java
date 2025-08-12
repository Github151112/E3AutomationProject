package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class HandlingHiddenWebelement extends BaseClass {

	public static void main(String[] args) throws InterruptedException {

		setUp(20, "https://www.facebook.com/r.php?entry_point=login");
			
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].value='transgender'",driver.findElement(By.id("custom_gender")));

	}

}
