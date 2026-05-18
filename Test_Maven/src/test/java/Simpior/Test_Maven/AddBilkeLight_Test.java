package Simpior.Test_Maven;

import org.testng.annotations.Test;

import Base_Class.AddBikeLight;
import Base_Class.MasterClass;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

public class AddBilkeLight_Test extends MasterClass {

	WebDriver driver;
	AddBikeLight obj2;

	@BeforeTest
	@Parameters({"BrowserName"})
	public void beforeTest(String str) {
		driver = this.openBrowser(str);
		driver = this.launchApp();
		obj2 = new AddBikeLight(driver);
	}

	@Test
	public void test1() {
		obj2.addBikeLight();
	}

	@Test
	public void test2() {
		obj2.getTextBike();
	}
	
	@AfterTest
    public void afterTest() {
		driver.close();
	}
}
