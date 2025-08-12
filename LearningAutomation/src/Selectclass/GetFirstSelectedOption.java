package Selectclass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class GetFirstSelectedOption {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/dropdown/multiSelect?sublist=1");
		Thread.sleep(5000);
		WebElement multiSeletDropdown = driver.findElement(By.id("select-multiple-native"));
		Select s = new Select(multiSeletDropdown);
		System.out.println(s.isMultiple());
		for(int i=0;i<5;i++)
		{
			s.selectByIndex(i);
		}
		
		List<WebElement> opt = s.getAllSelectedOptions();
		
		for(WebElement o:opt)
			System.out.println(o.getText());
	}
	

}
