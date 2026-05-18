package Simpior.Test_Maven;

import org.testng.annotations.Test;



import Base_Class.AddToCart;
import Base_Class.MasterClass;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class AddBackPack_Test extends MasterClass {

	WebDriver driver;
	AddToCart obj;

	
	@BeforeClass
	@Parameters({"BrowserName"})
	public void beforeTest(String str) {
		driver = this.openBrowser(str);
		driver = this.launchApp();
		obj = new AddToCart(driver);
	}

	@Test
	public void Test1() {
		obj.addProduct();
		String currentUrl=driver.getCurrentUrl();
		System.out.println(currentUrl);
		System.out.println("This is current url :"+driver.getCurrentUrl());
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
