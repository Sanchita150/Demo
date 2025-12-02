package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.calculator.net/interest-calculator.html");
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		WebElement element=driver.findElement(By.id("ccompound"));
	    Select dropdown=new Select(element); 
	    
	    dropdown.selectByIndex(4);
	    Thread.sleep(10000);
	    driver.quit();
		
		
	}

}
