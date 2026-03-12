package basics;


	import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
	import org.testng.annotations.BeforeTest;
	import org.testng.annotations.Test;

	public class backupstale {
		WebDriver driver;
		int i=10;
		
		@FindBy(xpath="//a[@title='Cart']")
		static
		WebElement cartOption;
		
		public backupstale(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		
//		public void staleElementExample() {
			public static void main(String[] args) {
			WebDriver driver 	= new ChromeDriver();
			driver.get("https://flipkart.com");
			driver.manage().window().maximize();
			//WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10000));
			//WebElement cartOption =wait.until(ExpectedConditions.presenceOfElementLocated((By.xpath("//a[@title='Cart']"))));
			//WebElement cartOption=driver.findElement(By.xpath("//a[@title='Cart']"));
			driver.navigate().refresh();
			cartOption.click();
		}
		}

//		@AfterTest
//		public void closedriver() {
//			driver.close();
//		}