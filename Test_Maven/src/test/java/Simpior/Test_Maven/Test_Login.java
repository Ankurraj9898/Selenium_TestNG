package Simpior.Test_Maven;

import org.testng.annotations.Test;

import Base_Class.MasterClass;
import utilites.My_Listener;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

@Listeners(My_Listener.class)
public class Test_Login extends MasterClass {
	
	
	public WebDriver driver;
 
  @BeforeTest
  public void beforeTest() {
	 driver= this.openBrowser("Chrome");
	 driver=this.launchApp();
  }

  @Test
  public void test1() {	
//	  System.out.println("Testing done");
//	  driver.get("https://www.saucedemo.com/");
//		driver.findElement(By.id("user-name")).sendKeys("standard_user");
//		driver.findElement(By.id("password")).sendKeys("secret_sauce");
//		driver.findElement(By.id("login-button")).click();
	
	  
	  
   }
  
  @AfterTest
  public void afterTest() {	
	  driver.close();
   }
}
