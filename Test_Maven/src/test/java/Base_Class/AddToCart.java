package Base_Class;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddToCart {
	WebDriver driver;

	public AddToCart(WebDriver driver) {
		this.driver = driver;
	}

	By AddToCarticon = By.id("add-to-cart-sauce-labs-backpack");
	By getText = By.className("inventory_item_desc");

	public void addProduct() {
		driver.findElement(AddToCarticon).click();
	}

	public void getTextt() {
		String str = driver.findElement(getText).getText();
		System.out.println(str);
	}

}
