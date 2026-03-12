package Keywords;


import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.utils.FileUtil;

public class GenericKeywords {
	public SoftAssert softAssert;
	public WebDriver driver;
	public Properties prop;
	public ExtentTest test;
	
	
	public void openBrowser(String browser) {
		log("opening the browser");
		if(browser.equals("Chrome")) {
			System.setProperty("webDriver.chrome.driver", "path//to//chrome//driver");
			driver = new ChromeDriver();
		}
		else if (browser.equals("Mozilla")) {
			System.setProperty("webDriver.gecko.driver", "path//to//firefox//driver");
		driver = new FirefoxDriver();
		}
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	public void navigate(String urlkey) {
		log("Navigating to "+ urlkey);
		driver.get(prop.getProperty(urlkey));
	}
	public void click(String locaterKey) {
		log("clicking on"+locaterKey);
	}
	public void type(String locaterKey,String data) {
		log("Typing in"+locaterKey+".Data"+data);
		getElement(locaterKey).sendKey(data);
	}
	public void log(String msg) {
		test.log(Status.INFO,msg);
	}
	public void reportFailure(String failureMsg,boolean stopOnFailure) {
		System.out.println("failureMsg");
		test.log(Status.FAIL,failureMsg);
		takeScreenShot();
		softAssert.fail("failureMsg");
		if(stopOnFailure)
			assertAll();
	}
	public void assertAll() {
		Reporter.getCurrentTestResult().getTestContext().setAttribute("criticalFailure","Y");
		
	}
	public void takeScreenShot() {
		Date d = new Date();
		String screenshotFile = d.toString().replace(":","_").replace(" ","_")+".png";
		File srcFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		try {
			FileUtils.copyFile(srcFile,new File(ExtentManager.screenshotFolderPath+"//"+screenshotFile));
		test.log(Status.INFO,"screenshot ->"+test.addScreenCaptureFromPath(ExtentManager.screenshotFolder+screenshotFile));	
		}catch (IOException e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	}
	
	

}
