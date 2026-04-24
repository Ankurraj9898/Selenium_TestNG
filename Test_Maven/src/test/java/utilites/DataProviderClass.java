package utilites;

import org.testng.annotations.DataProvider;

public class DataProviderClass {

	
	@DataProvider(name="Sample")
	public Object[][] dataProvide(){
		return new Object[][] {
			{"UserName", "Password"},
			{"UserName2", "Password2"}
		};
		
	}
}
