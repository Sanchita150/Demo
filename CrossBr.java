package Selenium;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
public class CrossBr {
	WebDriver driver;
	@BeforeTest
	@Parameters("browser")
	public void setup(String browser)throws Exception
{
	if(browser.equalsIgnoreCase("chrome")) {
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		 driver=new ChromeDriver();
	}
	else if(browser.equalsIgnoreCase("edge")) {
		System.setProperty("webdriver.edge.driver", "C:/edgedriver_win64/msedgedriver.exe");
		 driver=new EdgeDriver();
	}
	else {
		throw new Exception("Browser is not correct");
	}
}
	@Test
	public void petStoreTc1() throws InterruptedException{
		driver.get("https://petstore.octoperf.com");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Enter the Store")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Sign In")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.name("username")).sendKeys("sanchitag150");
		
		driver.findElement(By.name("password")).sendKeys("1sanchita456");
		
		driver.findElement(By.name("signon")).click();
		
		driver.findElement(By.name("username")).clear();
		
		driver.findElement(By.name("password")).clear();
		
	    driver.findElement(By.name("username")).sendKeys("j2ee");
	    Thread.sleep(3000);
	  
		driver.findElement(By.name("password")).sendKeys("j2ee");
		Thread.sleep(3000);
		driver.findElement(By.name("signon")).click();
		Thread.sleep(10000);
		driver.findElement(By.linkText("Sign Out")).click();
		
		driver.quit();  
		}
}
