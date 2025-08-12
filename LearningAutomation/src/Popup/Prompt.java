package Popup;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;

public class Prompt extends BaseClass {
	
	public static void main(String[] args) {
		
		setUp(20, "https://demoapps.qspiders.com/ui/alert/prompt?sublist=1");
		
		driver.findElement(By.xpath("//td[text()='SAMSUNG Galaxy']/preceding-sibling::td/input")).click();
		
		driver.findElement(By.id("deleteButton")).click();
		
		//switch the driver control from main page to alert popup
		Alert a = driver.switchTo().alert();
		a.sendKeys("i don't like this product");
		System.out.println(a.getText());
		a.accept();
		
	}

}
