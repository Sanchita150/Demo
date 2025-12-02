package Selenium;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class AnnotationExample {

	@Test
	public void tc1() {
		System.out.println("the priority is higher than other");
	}
	
	@Test(priority=1)
	void tc2(){
		System.out.println("test case 2  priority 1");
	}
	
	@Test(priority=2)
	 public void tc3(){
		System.out.println("test case 3 priority 2");
	}
	
	@BeforeTest
	public void tc4() {
		System.out.println("test case 4 before test");
	}
	
	@AfterTest
	public void tc5() {
		System.out.println("test case 5 after test");
	}
	
	@BeforeMethod
	public void tc6() {
		System.out.println("test case 6 begore method");
	}
	
	@AfterMethod
	public void tc7() {
		System.out.println("test case 7 after method");
		
	}
	
	
	

}
