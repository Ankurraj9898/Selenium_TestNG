package Base_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddBikeLight {
	
	WebDriver driver;
	
	public AddBikeLight(WebDriver driver) {
		this.driver = driver;
	}
	
	By AddBikeLight = By.id("add-to-cart-sauce-labs-bike-light");
	By GetText      = By.xpath("(//div[@class='inventory_item_desc'])[2]");
	
	public void addBikeLight() {
		driver.findElement(AddBikeLight).click();
	}

	public void getTextBike() {
		String str = driver.findElement(GetText).getText();
		System.out.println(str);
	}
	
    
}
