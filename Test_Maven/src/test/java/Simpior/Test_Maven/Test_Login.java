package Simpior.Test_Maven;

import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;

public class Test_Login extends MasterClass {
	
	WebDriver driver;
 
  @BeforeTest
  public void beforeTest() {
	 driver= this.openBrowser();
	 driver=this.launchApp();
  }

  @Test
  public void test1() {	
	  System.out.println("Testing done");
   }
  
}
