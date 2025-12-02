package Selenium;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Link {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.calculator.net/");
		driver.manage().window().maximize();
		
		//finds all <a> tags page the website .returns  a list of webelements representing each link
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		
		//returns total number of links found
		System.out.println("No. of links found:"+links.size());
		
		//Loops through each link (starting from index 1 not 0).you might want to start from 0 to include the first link.\f
		
		for(int i=1;i<links.size();i++) {
			
			//links.get(i).getText()-> gets the visible text of each link on the page .
			System.out.println("Name of the link is :"+links.get(i).getText());
		}
		int x=5;
		System.out.println("java"+10+20);
		
	}

}
