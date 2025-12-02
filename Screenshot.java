package Selenium;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ebay.com/");
		driver.manage().window().maximize();
		
		//take ss
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		
		//SAVE SS TO LOCATION
		File dest=new File("C:\\Users\\sanchita.ghosh\\OneDrive - HCL TECHNOLOGIES LIMITED\\Pictures\\Screenshots\\example.png");
		FileHandler.copy(src,dest);
		
		System.out.println("screenshot captured successsfully");
		driver.quit();
		
		
		 
	}

}
