package com.BStack.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

//import com.bStack.Utils.WaitUtils;

public class LoginPage {

	private WebDriver driver;

	public LoginPage(WebDriver driver) {

		this.driver = driver;
		// call initElements()
		PageFactory.initElements(driver, this);

	}

	// SignIn
	@FindBy(id = "signin")
	WebElement eleSignIn;

	// Username dropdown
	@FindBy(id = "username")
	WebElement drpUname;

	// Select username
	@FindBy(xpath = "//div[text()='demouser']")
	WebElement eleUname;

	// Password dropdown
	@FindBy(id = "password")
	WebElement drpPassword;

	// Select password
	@FindBy(xpath = "//div[text()='testingisfun99']")
	WebElement elePwd;

	// Login Button
	@FindBy(id = "login-btn")
	WebElement btnLogin;

	// Error message
	@FindBy(xpath = "//h3[text()='Invalid Username']")
	WebElement eleMsg;

	// logged user
	@FindBy(xpath = "//span[@class='username']")
	WebElement loggedUser;

	// Enter username
	@FindBy(id = "react-select-2-input")
	WebElement eleInputUserName;

	// enter password
	@FindBy(id = "react-select-3-input")
	WebElement eleInputPwd;

	// click on sign in
	public void clickOnSignIn() {
		eleSignIn.click();
	}

	// select username
	public void selectValidUserName() {
		drpUname.click();
		eleUname.click();
	}

	// select password
	public void selectValidPassword() {
		drpPassword.click();
		elePwd.click();
	}

	// Login with valid credentials
	public void verifyValidLogin() throws InterruptedException {

		selectValidUserName();
		selectValidPassword();
		btnLogin.submit();
		Thread.sleep(2000);
	}

	// Login with Invalid credentials
	public void verifyInvalidLogin() throws InterruptedException {
		eleInputUserName.sendKeys("test");
		Thread.sleep(5000);
		eleInputPwd.sendKeys("test123");
		Thread.sleep(5000);
		btnLogin.submit();
	}

	// Login with empty username/password
	public void clickOnLogin()
	{
	 btnLogin.submit();	
	}
	
	public String getErrorMsg() {
		return eleMsg.getText();
	}

	public String getLoggedUserName() {
		return loggedUser.getText();
	}

}
