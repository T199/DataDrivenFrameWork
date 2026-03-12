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
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class StaleElement {
	WebDriver driver;
	
	
	@FindBy(xpath="//a[@title='Cart']")
 	WebElement cartOption;
//	private By cartOption=By.xpath("//a[@title='Cart']");
	
	
	public StaleElement(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
	} 
	public void clickCart() {
		driver = new ChromeDriver();
		driver.get("https://flipkart.com");
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10000));
		WebElement cartOption =wait.until(ExpectedConditions.presenceOfElementLocated((By.xpath("//a[@title='Cart']"))));
		
//		WebElement cartOption =wait.until(ExpectedConditions.presenceOfElementLocated((By.xpath("//a[@title='Cart']"))));
		//WebElement cartOption=driver.findElement(By.xpath("//a[@title='Cart']"));
		//driver.navigate().refresh();
		cartOption.click();
	}
}
	


//	@AfterTest
//	public void closedriver() {
//		driver.close();
//	}


