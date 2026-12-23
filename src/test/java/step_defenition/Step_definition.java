package step_defenition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class Step_definition {
	WebDriver driver;
	
	
	@Given("user opens browser")
	public void user_opens_browser() {
	    // Write code here that turns the phrase above into concrete actions
	    driver = new ChromeDriver();
	    driver.get("https://practicetestautomation.com/practice-test-login/");
	}
	@When("user enters username and password")
	public void user_enters_username_and_password() {
	    // Write code here that turns the phrase above into concrete actions
	    driver.findElement(By.id("username")).sendKeys("student");
	    driver.findElement(By.id("password")).sendKeys("Password123");
	    
	}
	@And("user clicks login button")
	public void user_clicks_login_button() {
	    // Write code here that turns the phrase above into concrete actions
		driver.findElement(By.id("submit")).click();
	    
	}
	@Then("user should navigate homepage")
	public void user_should_navigate_homepage() {
	    // Write code here that turns the phrase above into concrete actions
	    driver.quit();
	}


}
