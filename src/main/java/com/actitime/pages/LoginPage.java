package com.actitime.pages;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.actitime.base.BasePage;
import com.actitime.utils.AutoConstant;
import com.actitime.utils.ConfigReader;
import com.actitime.utils.ExcelLibrary;

public class LoginPage extends BasePage implements AutoConstant {
	// ==================== DECLARATION ====================

	@FindBy(id = "username")
	private WebElement usernameTextbox;

	@FindBy(name = "pwd")
	private WebElement passwordTextbox;

	@FindBy(id = "loginButton")
	private WebElement loginButton;

	@FindBy(xpath = "//span[contains(text(),'Password is invalid')]")
	private WebElement errorMessage;

	// ==================== INITIALIZATION ====================

	public LoginPage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);
	}

	// ==================== UTILIZATION ====================

	public void openLoginPage() {
		driver.get(ConfigReader.get("url"));
	}

	public void enterUsername(String username) {
		sendKeys(usernameTextbox, username);
	}

	public void enterPassword(String password) {
		sendKeys(passwordTextbox, password);
	}

	public void clickOnLoginBtn() {
		click(loginButton);
	}
}