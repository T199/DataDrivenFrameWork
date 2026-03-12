package basePkg;

import org.testng.ITestContext;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import Keywords.ApplicationKeywords;

public class BaseTest{
	public ApplicationKeywords app;
	public ExtentReports rep;
	public ExtentTest test;
	@BeforeTest(alwaysRun=true)
	public void beforeTest(ITestContext context) {
		System.out.println("----- Before Test----");
		app= new ApplicationKeywords();
		context.setAttribute("app", app);
		rep= ExtentManager.getReports();
		test = rep.createTest(context.getCurrentXmlTest().getName());
		test.log(Status.INFO,"Starting test"+context.getCurrentXmlTest().getName());
	}
		@BeforeMethod(alwaysRun = true)
		public void beforeMethod(ITestContext context) {
			System.out.println("-----Before method----");
			app= (ApplicationKeywords)context.getAttribute("app");			
		}
		
		@AfterTest(alwaysRun=true)
		public void quit() {
			if(rep!=null) {
				rep.flush();
			}
			}
		
		
		
	}


