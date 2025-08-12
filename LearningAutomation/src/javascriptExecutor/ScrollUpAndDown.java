package javascriptExecutor;

import org.openqa.selenium.JavascriptExecutor;

public class ScrollUpAndDown extends BaseClass {

	public static void main(String[] args) throws InterruptedException {

		setUp(20, "https://www.zomato.com");

		JavascriptExecutor j = (JavascriptExecutor) driver;

		//scroll down
		for (int i = 0; i < 2; i++) {
			j.executeScript("window.scrollBy(0,1000)");
			Thread.sleep(2000);

		}
		
		//scroll up
		for (int i = 0; i < 2; i++) {
			j.executeScript("window.scrollBy(0,-1000)");
			Thread.sleep(2000);

		}

	}

}
