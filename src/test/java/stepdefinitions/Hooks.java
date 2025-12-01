package stepdefinitions;

import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.DriverManager;

public class Hooks {
	@Before
	public void start() {
		
		WebDriver driver=DriverManager.getDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
	}
	@After 
	public void tearDown() {
		
		DriverManager.closeDriver();
	}
}
