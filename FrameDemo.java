package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("C:/Users/sanchita.ghosh/Downloads/fExample1%201.html");
		driver.manage().window().maximize();
		
		//Finds all frame using iframe tag
		List<WebElement> iframeelements=driver.findElements(By.tagName("iframe"));
		System.out.println("total no of iframes are:"+iframeelements);
		
		//Switch by index
		driver.switchTo().frame(0);
		
		//print the source code of the frame
		System.out.println("Frame source:"+driver.getPageSource());
		driver.switchTo().defaultContent();
		
		//switch by name
		//switch by id
		
	}

}
