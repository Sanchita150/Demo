package Selenium;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		
		driver.get("http://softwaretestingplace.blogspot.com/2017/03/javascript-alert-test-page.html");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//div[@id='content']/button")).click();
		Thread.sleep(3000);
		Alert  alert=driver.switchTo().alert();
		System.out.println("the text of alert is:"+alert.getText());
		
		//alert.accept();//click on ok
		alert.dismiss();
		
		
	}

}
