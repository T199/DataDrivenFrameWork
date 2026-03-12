package basics;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class StaleElement2 {

	     WebDriver driver;
	     
	     @FindBy(xpath = "//a[@title='Cart']")
	     WebElement cartBy;
	    //By cartBy = By.xpath("//a[@title='Cart']");

	 //   private By cartBy = By.xpath("//a[@title='Cart']");

	    public StaleElement2(WebDriver driver) {
	        this.driver = driver;
	       PageFactory.initElements(driver, this); // ok for @FindBy fields, but prefer By for actions that follow navigation
	    }
	   @Test(alwaysRun=true)
	    public void openAndClickCart() {
	    	WebDriver driver = new ChromeDriver();
	        driver.get("https://flipkart.com");
	        driver.manage().window().maximize();
	        driver.navigate().refresh(); 


	        // refresh the page
	      
	        // wait and click using locator (re-finds element after refresh)
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	       wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//a[@title='Cart']")));
	       
	        cartBy.click();
	       
	    }
    @AfterTest(alwaysRun=true)
	    public void quit() {
	    	driver.quit();
	    }


}
