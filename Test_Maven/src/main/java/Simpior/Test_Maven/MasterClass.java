package Simpior.Test_Maven;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MasterClass {
	
	WebDriver driver;
	
	public WebDriver openBrowser() {
		WebDriverManager.chromedriver().setup();

        driver= new ChromeDriver();
		driver.manage().window().maximize();
		return driver;
	}
	
	
	public WebDriver launchApp() {
		driver.get("https://www.saucedemo.com/");
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		return driver;
	}

}
