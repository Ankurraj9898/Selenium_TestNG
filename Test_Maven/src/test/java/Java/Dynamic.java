package Java;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Base_Class.MasterClass;

public class Dynamic extends MasterClass {

	WebDriver driver;

	@BeforeClass
	public void beforeClass() {
		driver = this.openBrowser("Chome");
        
	}

	@Test
	public void dynamic() {

		driver.get("https://practice.expandtesting.com/dynamic-table");
	}

	@Test
	public void scrollDown() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver ;
		js.executeScript("window.scrollBy(0,500)");
	}
}
