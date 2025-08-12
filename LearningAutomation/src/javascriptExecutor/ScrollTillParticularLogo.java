package javascriptExecutor;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class ScrollTillParticularLogo extends BaseClass {

	public static void main(String[] args) {

		setUp(20, "https://www.zomato.com");

		WebElement scrollTill = driver.findElement(By.xpath(
				"//div[@class='relative flex w-screen flex-col items-center overflow-hidden bg-white']//img[@alt='eternal logo']"));
		JavascriptExecutor j = (JavascriptExecutor) driver;
		j.executeScript("arguments[0].scrollIntoView(false)", scrollTill);

	}

}
