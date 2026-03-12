package basics;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class gfg extends StaleElement{
	
	public gfg(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		//WebDriver driver= new ChromeDriver();
		StaleElement s = new StaleElement(null );
		s.clickCart();
		StaleElement s2 = new StaleElement(null );
		s2.clickCart();

		
	}
}

