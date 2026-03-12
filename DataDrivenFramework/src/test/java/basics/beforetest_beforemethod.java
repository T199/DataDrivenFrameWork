package basics;

import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class beforetest_beforemethod {
	
	@BeforeTest(alwaysRun=true)
	public void start() {
		System.out.println("in bedore test");
	}
	@BeforeMethod(alwaysRun=true)
	public void init() {
		System.out.println("initialised method");
	}
	@AfterMethod(alwaysRun=true)
	public void aftermethod() {
		System.out.println("in after method");
		
	}
	@AfterTest(alwaysRun=true)
	public void aftettest() {
		System.out.println("i am in after test");
		System.out.println("--------------------");
	}
	@Test(priority=1)
	public void login() {
		System.out.println("in lolgin test case");
	}
	@Test(priority=2)
	public void homepage() {
		System.out.println("i am in home page");
	}

}
