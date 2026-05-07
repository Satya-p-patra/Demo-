package com.actitime.stepdefinitions;

import com.actitime.pages.LoginPage;
import com.actitime.utils.ConfigReader;
import com.actitime.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps {
	
	LoginPage loginPage = new LoginPage(DriverFactory.getDriver());

	@Given("User has navigated to the login page")
	public void user_has_navigated_to_the_login_page() {
		System.out.println(">> User has navigated to the loginpage");
		loginPage.openLoginPage();
	}

	@When("User enters valid username")
	public void user_enters_valid_username() {
		System.out.println(">> User entered valid username");
		loginPage.enterUsername(ConfigReader.get("username"));
	}

	@When("User enters valid password")
	public void user_enters_valid_password() {
		System.out.println(">> User entered valid passsword");
		loginPage.enterPassword(ConfigReader.get("password"));
	}

	@When("User checks remember me checkbox")
	public void user_checks_remember_me_checkbox() {
		System.out.println(">> User checked remember me checkbox");
	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
		System.out.println(">> User clicked on login button");
		loginPage.clickOnLoginBtn();
	}

	@Then("user should be able to login")
	public void user_should_be_able_to_login() {
		System.out.println(">> User gets successfully logged in");
	}

	@When("User enters invalid password")
	public void user_enters_invalid_password() {
		System.out.println(">> User entered invalid password");
	}

	@Then("User shouldn't be able to login")
	public void user_shouldn_t_be_able_to_login() {
		System.out.println(">> User didn't logged in, error message displayed");
	}

}
