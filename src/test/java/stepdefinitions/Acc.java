package stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.DriverManager;

public class Acc {
	private final WebDriver driver= DriverManager.getDriver();
	private final WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	@When("i click the open new account")
	public void i_click_the_open_new_account() {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Open New Account"))).click();
	}

	@And("click on the savings")
	public void click_on_the_savings() {
	    Select chk=new Select(driver.findElement(By.xpath("//Select[@class='input']")));
	    chk.selectByVisibleText("SAVINGS");
	}

	@And("click open new account")
	public void click_open_new_account() {
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@class='button']"))).click();
	}

	@Then("the account need to open")
	public void the_account_need_to_open() {
	    Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[@class='title']"))).isDisplayed());
	}
}
