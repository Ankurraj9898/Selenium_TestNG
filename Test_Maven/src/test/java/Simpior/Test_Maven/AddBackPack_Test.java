package Simpior.Test_Maven;

import org.testng.annotations.Test;

import Base_Class.AddToCart;
import Base_Class.MasterClass;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

public class AddBackPack_Test extends MasterClass {

	WebDriver driver;
	AddToCart obj;

	@BeforeTest
	public void beforeTest() {
		driver = this.openBrowser();
		driver = this.launchApp();
		obj = new AddToCart(driver);
	}

	@Test
	public void Test1() {
		obj.addProduct();
	}
	
	@Test
	public void Test2() {
		obj.getTextt();
	}
	
	
	@AfterTest
    public void afterTest() {
		driver.close();
	}
}
