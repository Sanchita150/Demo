package Selenium;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollTobootom {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/browser-windows");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		WebElement element=driver.findElement(By.id("tabButton"));
		js.executeScript("arguments[0].scrollIntoView();", element);
		
		js.executeScript("window.scrollTo(0,documanet.body.scrollHeight)");
		
		//open all child windows
		Thread.sleep(3000);
		
		driver.findElement(By.id("tabButton")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("windowbButton")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("messageWindowbButton")).click();
		
		String mainWindowHandle= driver.getWindowHandle();
		System.out.println("The main window Handle is:"+mainWindowHandle);
		
		Set<String> allWindowHandles= driver.getWindowHandles();
		System.out.println("Child Windows are:"+allWindowHandles);
		
		Iterator<String> iterator = allWindowHandles.iterator();
		
		while(iterator.hasNext())
		{
			String ChildWindow = iterator.next();
			if(((String) mainWindowHandle).equalsIgnoreCase(ChildWindow))
			{
				driver.switchTo().window(ChildWindow);
				driver.close();
				System.out.println("The child window is closed");
			}
		}
		
		
		driver.quit();		

	}

}
