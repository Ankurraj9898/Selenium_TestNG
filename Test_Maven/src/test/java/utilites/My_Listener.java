package utilites;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import Simpior.Test_Maven.Test_Login;

public class My_Listener implements ITestListener {

	WebDriver driver;

	public void onTestFailure(ITestResult result) {

		Object obj = result.getInstance();
//		    Test_Login test = (Test_Login) obj;
//		    WebDriver driver = test.driver;

		driver = ((Test_Login) obj).driver;

		try {
			TakeScreenShot.takeSnapShot(driver);
		} catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println("SnapShot is working");
	}
}
