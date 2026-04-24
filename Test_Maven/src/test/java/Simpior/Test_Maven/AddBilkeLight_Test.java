package Simpior.Test_Maven;

import org.testng.annotations.Test;

import Base_Class.AddBikeLight;
import Base_Class.MasterClass;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class AddBilkeLight_Test extends MasterClass {

	WebDriver driver;
	AddBikeLight obj2;

	@BeforeTest
	public void beforeTest() {
		driver = this.openBrowser();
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
