package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.DriverManager;

public class Login {
	private final WebDriver driver=DriverManager.getDriver();
	private final WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(30));
	
	@Given("the site need to be loaded")
	public void the_site_need_to_be_loaded() {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='submit']")));
	}

	@When("i enter the {string} and the {string}")
	public void i_enter_the_and_the(String uname, String pass) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
		driver.findElement(By.name("username")).clear();
	    driver.findElement(By.name("username")).sendKeys(uname);
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
	    driver.findElement(By.name("password")).clear();
	    driver.findElement(By.name("password")).sendKeys(pass);
	    
	}

	@And("click the login button")
	public void click_the_login_button() {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@type='submit']")));
	    driver.findElement(By.xpath("//input[@type='submit']")).click();
	}

	@Then("redirected to homepage {string}")
	public void redirected_to_homepage(String res) {
	    if("success".equalsIgnoreCase(res)) {
//	    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='title']")));
	    	Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='title']"))).isDisplayed());
	    }
	    else {
	    	Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[@class='error']"))).isDisplayed());
	    }
	}

}
