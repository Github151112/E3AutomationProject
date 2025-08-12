package Selectclass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetOptions {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(5000);
		WebElement multiSeletDropdown = driver.findElement(By.id("select-multiple-native"));
		Select s = new Select(multiSeletDropdown);
		System.out.println(s.isMultiple());
//		List<WebElement> allOptions = s.getOptions();
//		for(WebElement option:allOptions)
//		{
//			System.out.println(option.getText());
//		}
		
		System.out.println(s.getWrappedElement().getText());
		
		/**
		 * create a dropdown using html give the options duplicate like 
		 * red , red , green , green.....
		 * you have to print the options but it should print only once.
		 * 
		 */
		
		
		
		
		
	}

}
